package com.team7.TTMD.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

@Service
public class TaskServiceImpl implements TaskService{

	@Autowired private TaskRepository taskRepository;
	@Autowired private UserRepository userRepository;
	@Autowired private ProjectRepository projectRepository;
	
	@Override
	public Task createTask(TaskCreateDTO dto, String userId) {
		validateRole(userId, "PM");
		
		Task task = new Task();
		task.setTitle(dto.getTitle());
		task.setStatus("TODO");
		
		Project project = projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new RuntimeException("Project Not Found"));
		task.setProject(project);
		return taskRepository.save(task);
	}

	@Override
	public Task assignTask(String taskId, String userId, String loginUserId) {
		validateRole(loginUserId, userId);
		
		Task task = taskRepository.findById(taskId)
				.orElseThrow(() -> new RuntimeException("Task not Found"));
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		task.setAssignedUser(user);
		return taskRepository.save(task);
	}

	@Override
	public List<Task> getTasksByProject(String projectId) {
		return taskRepository.findByProject(projectId);
	}

	@Override
	public List<Task> getTasksForUser(String userId) {
		return taskRepository.findByAssignedUser(userId);
	}

	@Override
	public Task updateTaskStatus(TaskStatusUpdateDTO dto, String loginUserId) {
		Task task = taskRepository.findById(dto.getTaskId())
				.orElseThrow(() -> new RuntimeException("Task not Found"));
		
		if (!task.getAssignedUser().getUserId().equals(loginUserId))
			throw new RuntimeException("Access Denied: You can only update your own tasks.");
		task.setStatus(dto.getNewStatus());
		return taskRepository.save(task);
	}
	
	private void validateRole(String userId, String requiredRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!requiredRole.equals(user.getRole())) {
            throw new RuntimeException("Access Denied: Required role is " + requiredRole);
        }
    }

}
