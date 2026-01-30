package com.team7.TTMD.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskCreateDTO {
	private String status;
	private String taskId;
	private String title;
	private String projectId;
	private String assignedUserId;
	private LocalDate deadline;
	private String description;
}