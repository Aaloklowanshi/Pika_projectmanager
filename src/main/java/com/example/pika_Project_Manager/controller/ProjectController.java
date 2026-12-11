package com.example.pika_Project_Manager.controller;

import com.example.pika_Project_Manager.dto.ProjectDto;
import com.example.pika_Project_Manager.entity.Project;
import com.example.pika_Project_Manager.services.ProjectService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ModelMapper modelMapper;
    private final ProjectService projectService;


    @GetMapping("/all")
    public ResponseEntity<Object> getAllProjects(@PathVariable(required = false) Long pid , @PathVariable(required = false) List<Long> pids) {
        return ResponseEntity.ok().body(projectService.getAllProjects(pid, pids));
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createProject(@RequestBody final ProjectDto project) {
        return ResponseEntity.ok().body(projectService.createProjectV2(modelMapper.map(project , Project.class)));
    }


}
