package com.example.pika_Project_Manager.entity;


import com.example.pika_Project_Manager.enums.ProjectType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.index.Indexed;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashSet;

@Getter
@Setter
@ToString
public class Project {

    @Transient
    public static final String SEQUENCE_NAME = "p_id";

    @Indexed(unique = true)
    private long pid;

    private String projectName;

    private List<ProjectType> projectType;
    private List<String> ticketTypes;
    private String realcompanyname;

    private String description;

    private Set<String> managers = new HashSet<>();

    private Set<String> qaLead = new HashSet<>();

    private Set<String> devTeam = new HashSet<>();

    private Set<String> qaTeam = new HashSet<>();

    private Set<String> viewers = new HashSet<>();


    private LinkedHashSet<String> taskFlow = new LinkedHashSet<>();

    @JsonIgnore
    private String createdBy;

    @JsonIgnore
    private long createdAt;

    @JsonIgnore private String updatedBy;

    @JsonIgnore
    private long updatedAt;

    private Set<String> env = new HashSet<>();

    private Map<String, Object> envDetails;
    private String status;

    @Transient
    private String avatar;
}

