package com.team7.TTMD.service;

import java.util.List;

import com.team7.TTMD.dto.TaskCreateDTO;
import com.team7.TTMD.dto.TaskStatusUpdateDTO;
import com.team7.TTMD.entity.Task;

public interface TaskService {
	Task createTask(TaskCreateDTO dto, String userId);
	Task assignTask(String projectId, String taskId, String memberUserId, String managerUserID);
	List<Task> getTasksByProject(String projectID);
	List<Task> getTasksForUser(String userId);
	Task updateTaskStatus(TaskStatusUpdateDTO dto, String userId);
	Task updateTask(String taskId, TaskCreateDTO dto, String pmUserId);
}