package com.example.taskflow.mapper;

import org.springframework.stereotype.Component;

import com.example.taskflow.dto.request.ProjectRequest;
import com.example.taskflow.dto.response.ProjectResponse;
import com.example.taskflow.entity.Project;

@Component
public class ProjectMapper {

    public Project toEntity(ProjectRequest request) {

        Project project = new Project();

        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setDeadline(request.getDeadline());

        return project;
    }

    public ProjectResponse toResponse(Project project) {

        ProjectResponse response = new ProjectResponse();

        response.setId(project.getId());
        response.setName(project.getName());
        response.setDescription(project.getDescription());
        response.setDeadline(project.getDeadline());

        response.setCreatedById(project.getCreatedBy().getId());
        response.setCreatedByName(project.getCreatedBy().getName());

        response.setCreatedAt(project.getCreatedAt());

        return response;
    }
}