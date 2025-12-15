package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "task_status_logs")
@Data
public class TaskStatusLog {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long statusLogId;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;

    private String oldStatus;
    private String newStatus;

    @ManyToOne 
    @JoinColumn(name = "changed_by")
    private User changedBy;

    private LocalDateTime changeDate;
}
