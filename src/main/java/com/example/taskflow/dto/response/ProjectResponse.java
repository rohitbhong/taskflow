package com.example.taskflow.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ProjectResponse {

    private Long id;
    private String name;
    private String description;
    private LocalDate deadline;
    private Long createdById;
    private String createdByName;
    private LocalDateTime createdAt;


}
