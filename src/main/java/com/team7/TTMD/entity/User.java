package com.team7.TTMD.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="TTMD_Users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User {
	@Id
    @Column(name="userid", nullable = false) // Match your original DB column
    private String userId;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="role", nullable = false)
    private String role;

    @Column(name="password", nullable = false) // Match your original DB column
    @JsonIgnore
    private String passWord;
}