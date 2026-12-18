package com.example.taskflow.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.taskflow.enums.Priority;
import com.example.taskflow.enums.TaskStatus;

import lombok.Data;

@Data
public class TaskResponse {

    private Long id;

    private String title;

    private String description;

    private Long projectId;

    private String projectName;

    private Long assignedToId;

    private String assignedToName;

    private Priority priority;

    private TaskStatus status;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}