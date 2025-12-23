package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import com.examly.springapp.model.Task;

public interface TaskService {
    Task addTask(Task task);
    List<Task> findAllTasks();
    Optional<Task> findTaskById(Long taskId);
    Task updateTask(Task task);
    void deleteTask(Long taskId);
    List<Task> findTasksByUserId(Long userId);
    List<Task> findTasksByStatus(String status);
}
