package com.project.backend.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.backend.entities.User;
import com.project.backend.repositories.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepo;
	private final BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}
	
	public User registerUser(User user) {
		
		//check if username or password exists:
		if (userRepo.findByUsername(user.getUsername()).isPresent())
			throw new RuntimeException("UserName already exists");
		
		if (userRepo.findByEmail(user.getEmail()).isPresent())
			throw new RuntimeException("Email is already registered");
		
		//Encrypt the password before storing in the DB:
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userRepo.save(user);
	}
}
