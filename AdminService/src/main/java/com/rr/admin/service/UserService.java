package com.rr.admin.service;

import java.util.Collections;
import java.util.List;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rr.admin.model.User;
import com.rr.admin.payload.ApiResponse;
import com.rr.admin.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User registerUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword() != null ? user.getPassword() : "1234567890"));
		return userRepository.save(user);
	}

	public ApiResponse authenticateUser(String email, String rawPassword) {
		User user = userRepository.findByEmail(email);
		if (user == null)
			return new ApiResponse(false, "User is not Valid ", HttpStatus.SC_OK, "User is not valid",
					Collections.emptyList());
		boolean matches = passwordEncoder.matches(rawPassword, user.getPassword());
		if (matches)
			return new ApiResponse(true, "SuccessFully login", HttpStatus.SC_OK, "SuccessFully login",
					Collections.emptyList());
		else
			return new ApiResponse(false, "User or passwrod is not Valid ", HttpStatus.SC_OK,
					"User or passwrod is not Valid", Collections.emptyList());
	}

	public List<User> findAll() {

		return userRepository.findAll();
	}

	public ApiResponse currentuser() {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication == null || !authentication.isAuthenticated()) {
				return new ApiResponse(false, "No authenticated user found", 401, null, null);
			}

			Object principal = authentication.getPrincipal();
			String username;

			if (principal instanceof UserDetails) {
				username = ((UserDetails) principal).getUsername();
			} else {
				username = principal.toString();
			}

			User user = userRepository.findByEmail(username);
			if (user == null) {
				new RuntimeException("User not found: " + username);
				return new ApiResponse(false, "User not found:", HttpStatus.SC_NOT_FOUND, "User is Not Present", null);
			}

			return new ApiResponse(true, "Current user fetched successfully", 200, user, null);
		} catch (Exception e) {
			return new ApiResponse(false, "Error fetching current user: " + e.getMessage(), 500, null, null);
		}
	}
}