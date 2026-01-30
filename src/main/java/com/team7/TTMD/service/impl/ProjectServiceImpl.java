package com.team7.TTMD.service.impl;

import java.util.List; 

import org.springframework.stereotype.Service;

import com.team7.TTMD.dto.ProjectDTO;
import com.team7.TTMD.entity.Project;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.mapper.ProjectMapper;
import com.team7.TTMD.repository.ProjectRepository;
import com.team7.TTMD.repository.UserRepository;
import com.team7.TTMD.service.ProjectService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

	private final ProjectRepository projectRepository;
	private final UserRepository userRepository;
	private final ProjectMapper projectMapper;

	@Override
	public Project createProject(ProjectDTO dto, String userId) {
		User creator = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("Logged-In User Not Found"));
		
		if (!"ADMIN".equals(creator.getRole()))
			throw new RuntimeException("Access Denied: Only ADMINs can create a Project");
		
		Project project = projectMapper.toEntity(dto);
		return projectRepository.save(project);
	}
	
	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

}
