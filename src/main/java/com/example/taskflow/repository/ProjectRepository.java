package com.example.taskflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskflow.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}