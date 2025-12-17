package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody(required = false) Task task) {
        if (task == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Task saved = taskService.addTask(task);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
public ResponseEntity<List<Task>> getAllTasks() {
    List<Task> tasks = taskService.findAllTasks();
    if (tasks.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(tasks, HttpStatus.OK);
}

    @GetMapping("/{taskId}")
public ResponseEntity<?> getTaskById(@PathVariable Long taskId) {
    Optional<Task> task = taskService.findTaskById(taskId);
    if (task.isPresent()) {
        return new ResponseEntity<>(task.get(), HttpStatus.OK);
    }
    return new ResponseEntity<>("Task not found with id " + taskId, HttpStatus.NOT_FOUND);
}

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task task) {
        task.setTaskId(taskId);
        Task updated = taskService.updateTask(task);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
