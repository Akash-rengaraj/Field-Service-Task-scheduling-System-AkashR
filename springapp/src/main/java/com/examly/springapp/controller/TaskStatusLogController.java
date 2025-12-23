package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService service;

    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog log) {
        TaskStatusLog saved = service.addStatusLog(log);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs() {
        List<TaskStatusLog> logs = service.getAllStatusLogs();
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable Long id) {
        TaskStatusLog log = service.getStatusLogById(id);
        if (log != null) {
            return new ResponseEntity<>(log, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable Long taskId) {
        List<TaskStatusLog> logs = service.getLogsByTaskId(taskId);
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getLogsByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = service.getLogsByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return new ResponseEntity<>("No logs found with oldStatus: " + oldStatus, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(logs, HttpStatus.OK);
    }
}
