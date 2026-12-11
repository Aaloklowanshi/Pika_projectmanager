package com.example.pika_Project_Manager.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProjectRequest {

    
    private Long pid;

    private String username;

    private String role;

    private String status;

    private String createdBy;

    private long createdAt;

    private String updatedBy;

    private long updatedAt;

    private String type;

}
