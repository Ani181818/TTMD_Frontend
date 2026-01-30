package com.team7.TTMD.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team7.TTMD.dto.LoginRequestDTO;
import com.team7.TTMD.entity.User;
import com.team7.TTMD.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AuthController {
	
	private final UserService userService;
	
	@PostMapping("/login")
	public ResponseEntity<User> login(@RequestBody LoginRequestDTO loginDto) {
		User user = userService.login(loginDto);
		// Return 200 OK with the authenticated user data
		return ResponseEntity.ok(user);
	}
}