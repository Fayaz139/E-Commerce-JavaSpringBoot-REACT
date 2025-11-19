package com.project.backend.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.backend.entities.User;
import com.project.backend.services.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService uService;
	
	@Autowired
	public UserController(UserService uService) {
		this.uService = uService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody User user) {
		try {
			User registeredUser = uService.registerUser(user);
			return ResponseEntity.ok(Map.of("message", "User registered successfully", "user", registeredUser));
		}
		catch (RuntimeException e){
			return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
		}
	}
}
