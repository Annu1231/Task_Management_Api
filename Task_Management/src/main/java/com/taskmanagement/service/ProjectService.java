package com.taskmanagement.service;

import java.util.List;
import com.taskmanagement.dto.ProjectDTO;

public interface ProjectService {

    ProjectDTO createProject(ProjectDTO dto);

    List<ProjectDTO> getAllProjects();

    ProjectDTO getProjectById(Long id);

    ProjectDTO updateProject(Long id, ProjectDTO dto);

    void deleteProject(Long id);
}