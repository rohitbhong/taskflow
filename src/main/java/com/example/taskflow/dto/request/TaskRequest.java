package com.example.taskflow.dto.request;

import java.time.LocalDate;

import com.example.taskflow.enums.Priority;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TaskRequest {

    @NotBlank(message = "Task title is required")
    private String title;

    @Size(max = 1000,
          message = "Description cannot exceed 1000 characters")
    private String description;

    @NotNull(message = "Employee ID is required")
    @Positive(message = "Employee ID must be positive")
    private Long assignedToId;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "Due date is required")
    @FutureOrPresent(message = "Due date cannot be in the past")
    private LocalDate dueDate;
}