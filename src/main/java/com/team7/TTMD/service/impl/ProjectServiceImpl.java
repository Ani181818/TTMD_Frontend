package com.team7.TTMD.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.team7.TTMD.entity.Project;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.repository.ProjectRepository;
import com.team7.TTMD.repository.UserRepository;
import com.team7.TTMD.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;
	@Autowired
	UserRepository userRepository;

	@Override
	public Project createProject(Project project, String userId) {
		User creator = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("Logged-In User Not Found"));
		if (!"ADMIN".equals(creator.getRole()))
			throw new RuntimeException("Access Denied: Only ADMINs can create a Project");
		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

}
