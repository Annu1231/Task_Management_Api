package com.taskmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskmanagement.entity.Project;

public interface ProjectRepository
        extends JpaRepository<Project, Long> {

}