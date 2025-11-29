package com.rr.admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rr.admin.payload.ApiResponse;
import com.rr.admin.payload.ProfilePayload;
import com.rr.admin.service.ProfileService;

@RestController
@RequestMapping("/profile")
@CrossOrigin(origins = "http://localhost:5173") 
public class ProfileController {

	@Autowired
	private ProfileService profileService;

	@GetMapping("byProfileId/{profileId}")
	public ApiResponse getchProfileByProfileId(@PathVariable Long profileId) {

		return profileService.fetchProfileByProfileId(profileId);
	}

	@GetMapping("byUserId/{userId}")
	public ApiResponse fetchProfileByUserId(@PathVariable Long userId) {

		return profileService.fetchProfileByUserId(userId);
	}

	@GetMapping("currentUser")
	public ApiResponse currentUserProfile(@RequestAttribute("userId") Long userId) {

		return profileService.fetchProfileByUserId(userId);
	}

	@PostMapping("addProfile")
	public ApiResponse addProfile(@RequestBody ProfilePayload profilePayload, @RequestAttribute("userId") Long userId) {

		return profileService.addProfile(profilePayload, userId);
	}

}
