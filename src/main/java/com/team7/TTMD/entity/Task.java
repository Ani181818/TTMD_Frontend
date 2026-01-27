package com.team7.TTMD.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name="TTMD_Tasks")
public class Task {
	@Id
	private String taskId;
	private String title;
	private String status;
	
	@ManyToOne
	@JoinColumn(name="projectId")
	private Project project;
	
	@ManyToOne
	@JoinColumn(name = "assignedUser")
	private User assignedUser;
}
