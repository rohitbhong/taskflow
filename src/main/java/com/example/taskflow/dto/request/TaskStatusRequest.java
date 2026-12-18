package com.example.taskflow.dto.request;

import com.example.taskflow.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskStatusRequest {

    @NotNull(message = "Task status is required")
    private TaskStatus status;
}