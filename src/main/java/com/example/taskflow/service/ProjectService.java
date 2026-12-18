package com.example.taskflow.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskflow.dto.request.ProjectRequest;
import com.example.taskflow.dto.response.ProjectResponse;
import com.example.taskflow.entity.Project;
import com.example.taskflow.entity.User;
import com.example.taskflow.exception.ResourceNotfoundException;
import com.example.taskflow.mapper.ProjectMapper;
import com.example.taskflow.repository.ProjectRepository;
import com.example.taskflow.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;

    // create a project by admin
    @Transactional
    public ProjectResponse createProject(ProjectRequest request,String email){

        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotfoundException("User not found"));
        Project project=projectMapper.toEntity(request);
        project.setCreatedBy(user);
       Project savedP= projectRepository.save(project);
       return projectMapper.toResponse(savedP);

        

    }

    // get list of all the projects by admin

    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects(){

        return projectRepository.findAll()
                                .stream()
                                .map(projectMapper::toResponse)
                                .toList();

        
    }

// get a project by id
    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long id) {
        Project project=projectRepository.findById(id).orElseThrow(()->new ResourceNotfoundException("project not found"));
        return projectMapper.toResponse(project);
    }


    // delete project by a id

    
    public String deleteProjectById(Long id) {
      
        Project project=projectRepository.findById(id).orElseThrow(()->new ResourceNotfoundException("project not found"));

        projectRepository.delete(project);
        return "project delete succesfully";
    }


    // update the project info by admin
    @Transactional
    public ProjectResponse updateProject(ProjectRequest request, Long id) {
        
        Project project=projectRepository.findById(id).orElseThrow(()->new ResourceNotfoundException("project not found"));

        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setDeadline(request.getDeadline());
        projectRepository.save(project);

        return projectMapper.toResponse(project);
      
    }


}
