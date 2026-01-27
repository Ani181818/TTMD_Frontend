package com.team7.TTMD.service;

import java.util.List;

import com.team7.TTMD.entity.User;

public interface UserService {
	User createUser(User newUser, String userId);
	List<User> getAllUsers();
	User getUserById(String userId);
}