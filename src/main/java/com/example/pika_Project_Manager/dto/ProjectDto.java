package com.example.pika_Project_Manager.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
public class ProjectDto {
    private long pid;

    @NotNull
    @Pattern(regexp = "^(?=.*[a-zA-Z])[a-zA-Z0-9_. -]*$", message = "Invalid value")
    private String projectName;


    @NotNull
//    @Schema(example = "[\"TEAM\", \"APPLICATION\"]")
//    private List<ProjectType> projectType;

    private String realcompanyname;

    private List<String> ticketTypes;

//    @NotBlank
//    private String description;
//
//    private Set<String> managers;
//
//    private Set<String> qaLead;
//
//    private Set<String> devTeam;
//
//    private Set<String> qaTeam;

    private Set<String> viewers;

    private Set<String> env;

//    @Field
    private LinkedHashSet<String> taskFlow = new LinkedHashSet<>();

//    private Map<String, Object> envDetails;

    @JsonIgnore
    private String createdBy;

    @JsonIgnore
    private long createdAt;

    @JsonIgnore
    private String updatedBy;

    @JsonIgnore
    private long updatedAt;

//    @Schema(example = "ACTIVE")
    private String status;
}
