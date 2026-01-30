package com.team7.TTMD.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.team7.TTMD.dto.TaskCreateDTO;
import com.team7.TTMD.dto.TaskStatusUpdateDTO;
import com.team7.TTMD.entity.Task;
import com.team7.TTMD.service.TaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class TaskController {
    
    private final TaskService taskService;
    
    // Project Manager creates the task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskCreateDTO dto, @RequestParam String pmUserId) {
        Task task = taskService.createTask(dto, pmUserId);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }
    
    @PutMapping("/{projectId}/{taskId}/assign/{userId}")
    public ResponseEntity<Task> assignTask(
    		@PathVariable String projectId,
            @PathVariable String taskId, 
            @PathVariable String userId, 
            @RequestParam String pmUserId) {
        Task updatedTask = taskService.assignTask(projectId, taskId, userId, pmUserId);
        return ResponseEntity.ok(updatedTask);
    }
    
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Task>> getTasksByProject(@PathVariable String projectId) {
        List<Task> tasks = taskService.getTasksByProject(projectId);
        return ResponseEntity.ok(tasks);
    }
    
    @PutMapping("/status")
    public ResponseEntity<Task> updateStatus(@RequestBody TaskStatusUpdateDTO dto, @RequestParam String userId) {
        Task updatedTask = taskService.updateTaskStatus(dto, userId);
        return ResponseEntity.ok(updatedTask);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksForUser(@PathVariable String userId) {
        return ResponseEntity.ok(taskService.getTasksForUser(userId));
    }
}	