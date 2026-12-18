package com.example.taskflow.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskflow.dto.request.TaskRequest;
import com.example.taskflow.dto.request.TaskStatusRequest;
import com.example.taskflow.dto.response.TaskResponse;
import com.example.taskflow.entity.Project;
import com.example.taskflow.entity.Task;
import com.example.taskflow.entity.User;
import com.example.taskflow.enums.Role;
import com.example.taskflow.enums.TaskStatus;
import com.example.taskflow.exception.InvalidTaskException;
import com.example.taskflow.exception.ResourceNotfoundException;
import com.example.taskflow.mapper.TaskMapper;
import com.example.taskflow.repository.ProjectRepository;
import com.example.taskflow.repository.TaskRepository;
import com.example.taskflow.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskMapper taskMapper;


    @Transactional
    public TaskResponse createTask(Long projectId, TaskRequest request) {


        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                    new ResourceNotfoundException("Project not found"));

        
        User employee = userRepository.findById(
                request.getAssignedToId())
                .orElseThrow(() ->
                    new ResourceNotfoundException("Employee not found"));

        if (employee.getRole() != Role.EMPLOYEE) {
            throw new InvalidTaskException(
                "Task can only be assigned to an employee");
        }

          if (request.getDueDate().isAfter(project.getDeadline())) {
            throw new InvalidTaskException(
                "Task due date cannot exceed project deadline");
        }

        Task task = taskMapper.toEntity(request);

        task.setProject(project);
        task.setAssignedTo(employee);
        task.setStatus(TaskStatus.PENDING);

        Task savedTask = taskRepository.save(task);

        return taskMapper.toResponse(savedTask);


        
        
    }


    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {

        return taskRepository.findAll().stream().map(taskMapper::toResponse).toList();
        
    }


    @Transactional(readOnly = true)
    public TaskResponse getSingleTask(Long taskId) {

        Task response=taskRepository.findById(taskId).orElseThrow(()->new ResourceNotfoundException("task not found"));
        return taskMapper.toResponse(response);
        
    }


    @Transactional
    public TaskResponse updateTask(Long taskId, TaskRequest request) {
        Task task=taskRepository.findById(taskId)
                                .orElseThrow(()-> new ResourceNotfoundException("Task not found"));

        User employee=userRepository.findById(request.getAssignedToId())
                                    .orElseThrow(()->new ResourceNotfoundException("emplyee not found"));
        
         if (employee.getRole() != Role.EMPLOYEE) {
                throw new InvalidTaskException(
            "Task can only be assigned to an employee");
              }
        
               if (request.getDueDate().isAfter(task.getProject().getDeadline())) {
                throw new InvalidTaskException(
            "Task due date cannot exceed project deadline");
    }
     task.setTitle(request.getTitle());
    task.setDescription(request.getDescription());
    task.setPriority(request.getPriority());
    task.setDueDate(request.getDueDate());
    task.setAssignedTo(employee);

    Task updatedTask = taskRepository.saveAndFlush(task);

    return taskMapper.toResponse(updatedTask);
    }


    @Transactional
    public String deleteTask(Long taskId) {

        Task task=taskRepository.findById(taskId).orElseThrow(()->new ResourceNotfoundException("task not found"));
        taskRepository.delete(task);
        return "delete task succesfully";
        
    }
    @Transactional(readOnly = true)
public List<TaskResponse> getMyTasks(String email) {

    User employee = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new ResourceNotfoundException("Employee not found"));

    return taskRepository.findByAssignedToId(employee.getId())
            .stream()
            .map(taskMapper::toResponse)
            .toList();
}

@Transactional
public TaskResponse updateTaskStatus(
        Long taskId, TaskStatusRequest request, String email) {

    Task task = taskRepository.findById(taskId)
            .orElseThrow(() ->
                new ResourceNotfoundException("Task not found"));

    if (!task.getAssignedTo().getEmail().equals(email)) {
        throw new AccessDeniedException(
            "You can only update your assigned tasks");
    }

    TaskStatus currentStatus = task.getStatus();
    TaskStatus newStatus = request.getStatus();

    if (currentStatus == newStatus) {
        return taskMapper.toResponse(task);
    }

    if ((currentStatus == TaskStatus.PENDING
            && newStatus == TaskStatus.IN_PROGRESS)
        || (currentStatus == TaskStatus.IN_PROGRESS
            && newStatus == TaskStatus.COMPLETED)) {

        task.setStatus(newStatus);

    } else {
        throw new InvalidTaskException("Invalid status transition");
    }

    Task updatedTask = taskRepository.saveAndFlush(task);

    return taskMapper.toResponse(updatedTask);
}




}
