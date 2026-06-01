package com.taskmanagement.service;

import java.util.List;
import com.taskmanagement.dto.TaskDTO;

public interface TaskService {

    TaskDTO createTask(TaskDTO dto);

    List<TaskDTO> getAllTasks();

    TaskDTO getTaskById(Long id);

    TaskDTO updateTask(Long id, TaskDTO dto);

    void deleteTask(Long id);
}