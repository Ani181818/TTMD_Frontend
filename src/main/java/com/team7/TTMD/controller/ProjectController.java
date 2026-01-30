package com.team7.TTMD.controller;

import java.util.List; 

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.team7.TTMD.dto.ProjectDTO;
import com.team7.TTMD.entity.Project;
import com.team7.TTMD.service.ProjectService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class ProjectController {
    
    private final ProjectService projectService;
    
    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody ProjectDTO projectDTO, @RequestParam String adminId) {
        Project createdProject = projectService.createProject(projectDTO, adminId);
        // Returns 201 Created
        return new ResponseEntity<>(createdProject, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        // Returns 200 OK
        return ResponseEntity.ok(projects);
    }
    
    
}