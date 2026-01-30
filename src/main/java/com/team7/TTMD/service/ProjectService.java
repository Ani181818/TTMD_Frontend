package com.team7.TTMD.service;

import java.util.List;

import com.team7.TTMD.dto.ProjectDTO;
import com.team7.TTMD.entity.Project;

public interface ProjectService {
	 Project createProject(ProjectDTO dto, String userId);
	 List<Project> getAllProjects();
}