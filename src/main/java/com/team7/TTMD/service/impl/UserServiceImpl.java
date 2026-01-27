package com.team7.TTMD.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.team7.TTMD.entity.User;
import com.team7.TTMD.repository.UserRepository;
import com.team7.TTMD.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User createUser(User newUser, String userId) {
		User creator = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Logged-in User not Found"));
		if (!"ADMIN".equals(creator.getRole()))
			throw new RuntimeException("Access Denied: Only ADMINS can create users");
		return userRepository.save(newUser);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(String userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found with ID: "+userId));
	}

}
