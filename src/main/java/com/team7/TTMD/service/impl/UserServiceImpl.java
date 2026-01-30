package com.team7.TTMD.service.impl;

import java.util.List; 
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.team7.TTMD.dto.LoginRequestDTO;
import com.team7.TTMD.dto.UserCreateDTO;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.mapper.UserMapper;
import com.team7.TTMD.repository.UserRepository;
import com.team7.TTMD.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public User login(LoginRequestDTO dto) {
        // 1. Find user by ID
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Invalid Credentials"));

        // 2. Compare raw password from DTO with hashed password from DB
        if (!passwordEncoder.matches(dto.getPassWord(), user.getPassWord())) {
            throw new RuntimeException("Invalid credentials!");
        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
    }

	@Override
	public User createUser(UserCreateDTO dto, String adminId) {
        // 1. Verify the person creating the user is an ADMIN
        User creator = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Logged-in User not Found"));
        
        if (!"ADMIN".equals(creator.getRole())) {
            throw new RuntimeException("Access Denied: Only ADMINS can create users");
        }
        
        if (userRepository.existsById(dto.getUserId())) {
            throw new RuntimeException("User creation failed: ID '" + dto.getUserId() + "' is already taken.");
        }
        
        User newUser = userMapper.toEntity(dto);
        
        // 2. IMPORTANT: Hash the password before saving to Oracle DB
        // Without this, login will never work!
        String encodedPassword = passwordEncoder.encode(dto.getPassWord());
        newUser.setPassWord(encodedPassword);

        return userRepository.save(newUser);
	}
}