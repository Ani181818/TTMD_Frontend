package com.team7.TTMD.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team7.TTMD.dto.LoginRequestDTO;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/login")
	public User login (@RequestBody LoginRequestDTO loginDto) {
		return userService.getUserById(loginDto.getUserId());
	}
}
