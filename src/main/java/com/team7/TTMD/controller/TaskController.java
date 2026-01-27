package com.team7.TTMD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {
	@Autowired
	private TaskService taskService;
	
	//Project Manager creates the task
	@PostMapping
	public Task createTask(@RequestBody TaskCreateDTO dto, @RequestParam String pmUserId) {
		return taskService.createTask(dto, pmUserId);
	}
	
	@PutMapping("/{taskId}/assign/{userId}")
	public Task assignTask(@PathVariable String taskId, @PathVariable String userId, @RequestParam String pmUserId) {
		return taskService.assignTask(taskId, userId, pmUserId);
	}
	
	@GetMapping("/project/{projectId}")
	public List<Task> getTasksByProject(@PathVariable String projectId){
		return taskService.getTasksByProject(projectId);
	}
	
	@PutMapping("/status")
	public Task updateStatus(@RequestBody TaskStatusUpdateDTO dto, @RequestParam String UserId) {
		return taskService.updateTaskStatus(dto, UserId);
	}
}