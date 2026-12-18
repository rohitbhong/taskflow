package com.example.taskflow.mapper;

import org.springframework.stereotype.Component;

import com.example.taskflow.dto.request.TaskRequest;
import com.example.taskflow.dto.response.TaskResponse;
import com.example.taskflow.entity.Task;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        return task;
    }

    public TaskResponse toResponse(Task task) {

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());

        response.setProjectId(task.getProject().getId());
        response.setProjectName(task.getProject().getName());

        response.setAssignedToId(task.getAssignedTo().getId());
        response.setAssignedToName(task.getAssignedTo().getName());

        response.setPriority(task.getPriority());
        response.setStatus(task.getStatus());
        response.setDueDate(task.getDueDate());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());

        return response;
    }
}