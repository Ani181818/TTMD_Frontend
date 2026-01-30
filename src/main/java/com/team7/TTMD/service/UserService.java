package com.team7.TTMD.service;

import java.util.List;

import com.team7.TTMD.dto.LoginRequestDTO;
import com.team7.TTMD.dto.UserCreateDTO;
import com.team7.TTMD.entity.User;

public interface UserService {
	User createUser(UserCreateDTO dto, String adminId);
	List<User> getAllUsers();
	User getUserById(String userId);
	User login (LoginRequestDTO dto);
}