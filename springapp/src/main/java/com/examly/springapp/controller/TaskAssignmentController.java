package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @Autowired
    private TaskAssignmentService service;

    @PostMapping
    public ResponseEntity<TaskAssignment> addAssignment(@RequestBody TaskAssignment assignment) {
        TaskAssignment saved = service.addAssignment(assignment);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUserId(@PathVariable Long userId) {
        List<TaskAssignment> assignments = service.getAssignmentsByUserId(userId);
        if (assignments.isEmpty()) {
            return new ResponseEntity<>("No assignments found for user id: " + userId, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }
}
