package com.team7.TTMD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.team7.TTMD.entity.Task;

public interface TaskRepository extends JpaRepository<Task, String>{
	List<Task> findByProject_ProjectId(String projectId);
	List<Task> findByAssignedUser_UserId(String userId);
}