package com.Todo.Task.Manager.Service;

import com.Todo.Task.Manager.DTO.TaskCreateDTO;
import com.Todo.Task.Manager.DTO.TaskDTO;
import com.Todo.Task.Manager.Enum.Priority;
import com.Todo.Task.Manager.Enum.TaskStatus;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    TaskDTO createTask(TaskCreateDTO taskCreateDTO);
    Optional<TaskDTO> getTaskById(Long id);
    List<TaskDTO> getAllTasks();
    List<TaskDTO> getTasksByStatus(TaskStatus status);
    List<TaskDTO> getTasksByPriority(Priority priority);
    TaskDTO updateTask(Long id, TaskCreateDTO taskCreateDTO);
    TaskDTO updateTaskStatus(Long id, TaskStatus status);
    void deleteTask(Long id);
    List<TaskDTO> searchTasks(String keyword);
    List<TaskDTO> getOverdueTasks();
    long getTaskCountByStatus(TaskStatus status);
}
