package com.team7.TTMD.mapper;

import org.springframework.stereotype.Component;

import com.team7.TTMD.dto.TaskCreateDTO;
import com.team7.TTMD.entity.Task;

@Component
public class TaskMapper {
	public Task toEntity(TaskCreateDTO dto) {
		if (dto == null) return null;
		
		Task task = new Task();
		task.setTitle(dto.getTitle());
		task.setDescription(dto.getDescription());
		task.setDeadline(dto.getDeadline());
		return task;
	}
	
	public TaskCreateDTO toDto(Task task){
		if (task == null) return null;
		
		TaskCreateDTO dto = new TaskCreateDTO();
		dto.setTitle(task.getTitle());
		dto.setDescription(task.getDescription());
		dto.setDeadline(task.getDeadline());
		if (task.getProject() != null) {
            dto.setProjectId(task.getProject().getProjectId());
        }
		return dto;
	}
}