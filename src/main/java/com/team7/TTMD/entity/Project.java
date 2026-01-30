package com.team7.TTMD.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="TTMD_Projects")
public class Project {
	@Id
    @Column(name="projectid", nullable = false)
    private String projectId;

    @Column(name="projectname", nullable = false)
    private String projectName;

    @Column(name="project_description") // Ensure this matches your DBeaver exactly
    private String projectDescription;
}