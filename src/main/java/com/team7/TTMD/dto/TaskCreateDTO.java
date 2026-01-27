package com.team7.TTMD.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskCreateDTO {
	private String title;
	private String projectId;
	private String assignedUserId;
}