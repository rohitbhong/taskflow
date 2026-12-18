package com.example.taskflow.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskflow.dto.request.TaskRequest;
import com.example.taskflow.dto.request.TaskStatusRequest;
import com.example.taskflow.dto.response.TaskResponse;
import com.example.taskflow.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponse>createTask(@PathVariable Long projectId,@Valid @RequestBody TaskRequest request){

        TaskResponse response=taskService.createTask(projectId,request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

        
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>>getAllTasks(){

        return ResponseEntity.ok(taskService.getAllTasks());
        
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<TaskResponse>getSingleTask( @PathVariable("id") Long taskId){

        return ResponseEntity.ok(taskService.getSingleTask(taskId));
    }

    @PutMapping("/tasks/{taskId}")
    public ResponseEntity<TaskResponse>updateTask(@PathVariable Long taskId,@Valid @RequestBody TaskRequest request){

        return ResponseEntity.ok(taskService.updateTask(taskId,request));
    }

    @DeleteMapping("/tasks/{taskId}")
    public ResponseEntity<String>deleteTask(@PathVariable Long taskId){

        return ResponseEntity.ok(taskService.deleteTask(taskId));
        
    }

    @GetMapping("/tasks/my")
    public ResponseEntity<List<TaskResponse>> getMyTasks(Authentication authentication){

        String email=authentication.getName();
        return ResponseEntity.ok(taskService.getMyTasks(email));

        
    }

    @PatchMapping("/tasks/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
        @PathVariable Long taskId,
        @Valid @RequestBody TaskStatusRequest request,
        Authentication authentication) {

    String email = authentication.getName();

    return ResponseEntity.ok(
        taskService.updateTaskStatus(taskId, request, email)
    );
}

}
