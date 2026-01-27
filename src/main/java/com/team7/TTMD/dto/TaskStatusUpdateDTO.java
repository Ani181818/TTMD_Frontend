package com.team7.TTMD.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskStatusUpdateDTO {
	private String taskId;
	private String newStatus;
}
