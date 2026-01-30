package com.team7.TTMD.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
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
    @Column(name="taskid", nullable = false)
    private String taskId;

    @Column(name="title", nullable = false)
    private String title;

    @Column(name="status", nullable = false)
    private String status;

    @Column(name="deadline")
    private LocalDate deadline;

    @Column(name="description")
    private String description;

    @ManyToOne
    @JoinColumn(name="projectid", nullable = false) // This links to the existing 'projectid' column
    private Project project;
    
    @ManyToOne
    @JoinColumn(name = "assigneduser") // This links to the existing 'assigneduser' column
    private User assignedUser;
}
