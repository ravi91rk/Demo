package com.rr.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rr.admin.model.User;
import com.rr.admin.payload.ApiResponse;
import com.rr.admin.service.UserService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping
	public List<User> getAllUsers() {
		return userService.findAll();
	}

	@PostMapping
	public User createUser(@RequestBody User user) {
		return userService.registerUser(user);
	}

	@GetMapping("/singin")
	public ApiResponse authenticateUser(@RequestParam String emailId, @RequestParam String password) {

		return userService.authenticateUser(emailId, password);

	}
	
	@GetMapping("/currentUser")
	public ApiResponse currentUser() {
		
		return userService.currentuser();
		
		
	}

}