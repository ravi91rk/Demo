package com.rr.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rr.auth.payload.ApiResponse;
import com.rr.auth.payload.ClothPayload;
import com.rr.auth.payload.JeweleryPayload;
import com.rr.auth.payload.UserDto;
import com.rr.auth.productItem.ClothService;
import com.rr.auth.productItem.JeweleryService;
import com.rr.auth.service.AuthService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@Autowired
	private JeweleryService jeweleryService;
	
	@Autowired
	private ClothService clothService;
	
	

	@PostMapping("/register")
	public ApiResponse register(@RequestBody UserDto userdto) {
		return authService.registerUser(userdto);

	}

	@PostMapping("/login")
	public ApiResponse login(@RequestParam String email, @RequestParam String password) {
		System.out.println("email------"+email+" --password---"+password);
		return authService.loginService(email, password);
	}
	

	@PostMapping(value = "/uploadProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ApiResponse uploadProduct(@ModelAttribute JeweleryPayload payload, @RequestHeader("userId") String userId) {
		return jeweleryService.addJewelryItem(payload, userId);

	}
	
	@PostMapping(value = "/uploadClothProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ApiResponse uploadClothProduct(@ModelAttribute ClothPayload payload, @RequestHeader("userId") String userId)
	{
		userId ="10";
		return clothService.addClothItem(payload, userId);

	}
	
	@GetMapping("/fetchAllProduct")
	public ApiResponse fetchAllProduct() {
		System.out.println("gii");
		return jeweleryService.fetchAllProduct();
	}
	
	@GetMapping("/fetchJeweleryProduct")
	public ApiResponse fetchJeweleryProduct(@RequestParam String category) {
		return jeweleryService.fetchJeweleryProduct(category);
	}
	
	@GetMapping("/fetchClothProduct")
	public ApiResponse fetchClothProduct() {
		return clothService.fetchClothProduct();
	}
	
	
	@GetMapping("/fetchClothByCategory")
	public ApiResponse fetchByCategory(@RequestParam String category) {
	    return clothService.fetchByCategory(category);
	}
}
