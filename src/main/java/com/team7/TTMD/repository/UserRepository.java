package com.team7.TTMD.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.team7.TTMD.entity.User;

public interface UserRepository extends JpaRepository<User, String>{

}