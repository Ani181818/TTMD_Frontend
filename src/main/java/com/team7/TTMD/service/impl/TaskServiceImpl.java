package com.team7.TTMD.service.impl;

import java.util.List; 

import org.springframework.stereotype.Service;

import com.team7.TTMD.dto.TaskCreateDTO;
import com.team7.TTMD.dto.TaskStatusUpdateDTO;
import com.team7.TTMD.entity.Project;
import com.team7.TTMD.entity.Task;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.repository.ProjectRepository;
import com.team7.TTMD.repository.TaskRepository;
import com.team7.TTMD.repository.UserRepository;
import com.team7.TTMD.service.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;
	private final ProjectRepository projectRepository;
	
	@Override
	public Task createTask(TaskCreateDTO dto, String userId) {
		validateRole(userId, "PM");
		
		Task task = new Task();
		task.setTaskId(dto.getTaskId());
		task.setTitle(dto.getTitle());
		task.setStatus("TODO");
		task.setDescription(dto.getDescription());
		task.setDeadline(dto.getDeadline());
		
		Project project = projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new RuntimeException("Project Not Found"));
		task.setProject(project);
		return taskRepository.save(task);
	}
	
	@Override
	public Task assignTask(String projectId, String taskId, String userId, String loginUserId) {
	    validateRole(loginUserId, "PM");
	    
	    Task task = taskRepository.findById(taskId)
	            .orElseThrow(() -> new RuntimeException("Task not found"));

	    // CHECK: Does this task actually belong to the project in the URL?
	    if (!task.getProject().getProjectId().equals(projectId)) {
	        throw new RuntimeException("Mismatch: Task " + taskId + " does not belong to Project " + projectId);
	    }

	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    
	    task.setAssignedUser(user);
	    return taskRepository.save(task);
	}

	@Override
	public List<Task> getTasksByProject(String projectId) {
		return taskRepository.findByProject_ProjectId(projectId);
	}

	@Override
	public List<Task> getTasksForUser(String userId) {
		return taskRepository.findByAssignedUser_UserId(userId);
	}

	@Override
	public Task updateTaskStatus(TaskStatusUpdateDTO dto, String loginUserId) {
		Task task = taskRepository.findById(dto.getTaskId())
				.orElseThrow(() -> new RuntimeException("Task not Found"));
		
		if (!task.getAssignedUser().getUserId().equals(loginUserId))
			throw new RuntimeException("Access Denied: You can only update your own tasks.");
		task.setStatus(dto.getStatus());
		return taskRepository.save(task);
	}
	
	@Override
	public Task updateTask(String taskId, TaskCreateDTO dto, String pmUserId) {
	    // 1. Validation: Is the person an ADMIN or PM?
	    validateRole(pmUserId, "PM"); 

	    // 2. Find the existing task
	    Task existingTask = taskRepository.findById(taskId)
	            .orElseThrow(() -> new RuntimeException("Task not found"));

	    // 3. Update fields from DTO
	    existingTask.setTitle(dto.getTitle());
	    existingTask.setDescription(dto.getDescription());
	    existingTask.setDeadline(dto.getDeadline());
	    existingTask.setStatus(dto.getStatus());
	    // Note: Project usually doesn't change, but you could add that logic here.

	    return taskRepository.save(existingTask);
	}
	
	private void validateRole(String userId, String... allowedRoles) {
	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    
	    boolean isAllowed = false;
	    for (String role : allowedRoles) {
	        if (role.equals(user.getRole())) {
	            isAllowed = true;
	            break;
	        }
	    }

	    if (!isAllowed) {
	        throw new RuntimeException("Access Denied: You do not have permission for this action.");
	    }
	}

}
