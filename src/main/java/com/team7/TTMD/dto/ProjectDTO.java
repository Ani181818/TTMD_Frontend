package com.team7.TTMD.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDTO {
	private String projectId;
	private String projectName;
	private String projectDescription;
}
