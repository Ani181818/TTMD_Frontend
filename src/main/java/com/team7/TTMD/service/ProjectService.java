package com.team7.TTMD.service;

import java.util.List;

import com.team7.TTMD.entity.Project;
import com.team7.TTMD.entity.User;

public interface ProjectService {
	 Project createProject(Project project, String userId);
	 List<Project> getAllProjects();
}