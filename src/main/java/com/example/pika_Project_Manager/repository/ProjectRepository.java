package com.example.pika_Project_Manager.repository;

import com.example.pika_Project_Manager.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Project findByProjectNameAndRealcompanynameAndStatus(String projectName, String realcompanyname, String status);
}
