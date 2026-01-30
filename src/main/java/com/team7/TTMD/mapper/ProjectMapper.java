package com.team7.TTMD.mapper;

import org.springframework.stereotype.Component; 

import com.team7.TTMD.dto.ProjectDTO;
import com.team7.TTMD.entity.Project;

@Component
public class ProjectMapper {
	public Project toEntity(ProjectDTO dto) {
        if (dto == null) return null;
        Project project = new Project();
        project.setProjectId(dto.getProjectId());
        project.setProjectName(dto.getProjectName());
        project.setProjectDescription(dto.getProjectDescription());
        return project;
    }

    public ProjectDTO toDto(Project project) {
        if (project == null) return null;
        ProjectDTO dto = new ProjectDTO();
        dto.setProjectId(project.getProjectId());
        dto.setProjectName(project.getProjectName());
        dto.setProjectDescription(project.getProjectDescription());
        return dto;
    }
}
