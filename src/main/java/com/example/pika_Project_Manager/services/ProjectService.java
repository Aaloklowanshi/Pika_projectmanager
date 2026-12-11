package com.example.pika_Project_Manager.services;

import com.example.pika_Project_Manager.dto.CustomUserDetails;
import com.example.pika_Project_Manager.entity.Project;
import com.example.pika_Project_Manager.enums.ProjectType;
import com.example.pika_Project_Manager.exception.CustomDataException;
import com.example.pika_Project_Manager.repository.ProjectRepository;
import com.example.pika_Project_Manager.util.ProjectUtils;
import com.example.pika_Project_Manager.util.UserUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProjectService {
    @Value("${user.manager.url}")
    private String userManagerUrl;

    private final UserUtils userUtils;
    private final ProjectRepository projectRepository;
    private final ProjectUtils projectUtils;



    public Map<String, Object> createProjectV2(final Project project) {
        CustomUserDetails userDtoDetails = userUtils.getLoggedUserDetails();

        Project existingProject = checkIfProjectExistsAndIsActive(project, userDtoDetails);

        Map<String, Object> responseMap = new HashMap<>();
        if (existingProject == null) {
            if (userDtoDetails.getRole().equalsIgnoreCase("ADMIN") || userDtoDetails.getRole().equalsIgnoreCase("SUPERADMIN") || userDtoDetails.getRealCompany().equalsIgnoreCase("INDIVIDUAL")) {
                Project savedProject = saveProject(project, userDtoDetails);
                if (!userDtoDetails.getRealCompany().equalsIgnoreCase("individual")) {
                    log.info("Send mail notification for project: {} and user: {}", project, userDtoDetails);
//                    sendProjectMail(savedProject, userDtoDetails.getUsername());
                    List<String> audience = projectUtils.getListOfCompanyAdmins(userDtoDetails.getRealCompany(), false);
                    projectUtils.createNotification(userDtoDetails.getUsername() + " created a new project: " + savedProject.getProjectName(), audience, ADMIN_KEY);
                }
                responseMap.put("ID", savedProject.getPid());
                responseMap.put("NAME", savedProject.getProjectName());
            } else {
                Project draftProjectForUser = draftProjectForUser(project, userDtoDetails);
                log.info("Send mail notification for drafting project: {} and user: {}", project, userDtoDetails);
//                sendProjectMailWhileDrafting(draftProjectForUser, userDtoDetails);
                List<String> audience = projectUtils.getListOfCompanyAdmins(userDtoDetails.getRealCompany(), false);
                projectUtils.createNotification(userDtoDetails.getUsername() + " drafted a new project: " + draftProjectForUser.getProjectName() + ". Please take necessary action", audience, ADMIN_KEY);
                responseMap.put("ID", draftProjectForUser.getPid());
                responseMap.put("NAME", draftProjectForUser.getProjectName());
                responseMap.put("MESSAGE", "Drafted");
            }
        } else {
            log.warn("Project already exists: {}", existingProject);
            throw new CustomDataException(ProjectResponseConstants.PROJECT_NAME_ALREADY_EXISTS, null, Failure, HttpStatus.CONFLICT);
        }
        return responseMap;
    }

    private Project checkIfProjectExistsAndIsActive(final Project project, final CustomUserDetails userDtoDetails) {
        return projectRepository.findByProjectNameAndRealcompanynameAndStatus(project.getProjectName().toUpperCase().trim(), userDtoDetails.getRealCompany().toUpperCase(), "ACTIVE");
    }

    private Project saveProject(final Project project, final CustomUserDetails userDto) {
        String username = userDto.getUsername();
       project.setProjectName(project.getProjectName().toUpperCase().trim());
        project.setCreatedBy(username);
        project.setCreatedAt(new Date().getTime());
        project.setRealcompanyname(userDto.getRealCompany().toUpperCase());
        project.setStatus("ACTIVE");
        if (project.getTaskFlow() != null && !project.getTaskFlow().isEmpty()) {
            project.setTaskFlow(project.getTaskFlow());
        }
        if (project.getProjectType().contains(ProjectType.TASKBOARD)) {
            validateAndSetEnvironment(project);
        } else {
            project.setEnv(new HashSet<>());
        }
        if (project.getTicketTypes() == null || project.getTicketTypes().isEmpty()) {
            project.setTicketTypes(List.of(TicketType.TASK.toString()));
        } else if (!project.getTicketTypes().contains(TicketType.TASK.toString())) {
            throw new CustomDataException("Please select Task field in ticket types", null, Failure, HttpStatus.NOT_ACCEPTABLE);
        }
        if (userQuota != null && !project.getProjectType().contains(TEAM)) {
            Update update = new Update().set(PROJECTS, userQuota.getProjects() - 1);
            mongoOperations.updateFirst(new Query(Criteria.where(USERNAME).is(username)), update, UserQuota.class);
        }
        return saveProjectRolesForNewProject(project, username);
    }



}
