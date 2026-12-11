package com.example.pika_Project_Manager.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class ProjectRole {

    private long pid;

    private String username;

    private String role;

    private String status;

    private String createdBy;

    private long createdAt;

    private String updatedBy;

    private long updatedAt;

}
