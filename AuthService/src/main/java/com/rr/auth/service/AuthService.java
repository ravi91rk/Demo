package com.rr.auth.service;

import java.util.Collections;

import org.apache.hc.core5.http.HttpStatus;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rr.auth.config.JwtUtil;
import com.rr.auth.model.JewelryItem;
import com.rr.auth.model.User;
import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.UserDto;
import com.rr.auth.repository.JewelryItemRepository;
import com.rr.auth.repository.UserRepository;


@Service
public class AuthService {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JewelryItemRepository jewelryRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ModelMapper modelMapper;

	public ApiResponse loginService(String email, String password) {
		try {
			authManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
			String token = jwtUtil.generateToken(email);
			return new ApiResponse(true, "Bearer", HttpStatus.SC_OK, token, Collections.emptyList());
		} catch (BadCredentialsException ex) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_UNAUTHORIZED, "Invalid credentials",
					Collections.emptyList());
		}
	}

	public ApiResponse registerUser(UserDto userdto) {

		if (userRepository.findByEmail(userdto.getEmail()).isPresent()) {
			return new ApiResponse(false, "ERROR", HttpStatus.SC_CONFLICT, "Email already registered",
					Collections.emptyList());
		}
		User user = modelMapper.map(userdto, User.class);
		user.setPassword(passwordEncoder.encode(userdto.getPassword()));
		if (user.getRole() == null)
			user.setRole("ROLE_USER");

		User saved = userRepository.save(user);
		saved.setPassword(null); // hide password in response
		return new ApiResponse(true, "SUCCESS", HttpStatus.SC_CREATED, user, Collections.emptyList());

//		user.setPassword(passwordEncoder.encode(user.getPassword() != null ? user.getPassword() : "1234567890"));
//		return userRepository.save(user);

//		return null;
	}
	
	

}
