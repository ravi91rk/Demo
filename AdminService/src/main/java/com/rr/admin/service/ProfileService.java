package com.rr.admin.service;

import java.util.Collections;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rr.admin.model.Profile;
import com.rr.admin.model.User;
import com.rr.admin.payload.ApiResponse;
import com.rr.admin.payload.ProfilePayload;
import com.rr.admin.repository.ProfileRepository;
import com.rr.admin.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProfileService {

	@Autowired
	private ProfileRepository profileRepository;

	@Autowired
	private UserRepository userRepository;

	public ApiResponse fetchProfileByProfileId(Long profileId) {
		Profile profile = profileRepository.findByProfileId(profileId);
		if (profile != null)
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, profile, Collections.emptyList());
		else
			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Profile is not Present", Collections.emptyList());
	}

	public ApiResponse fetchProfileByUserId(Long userId) {
		Profile profile = profileRepository.findByUserId(userId);
		if (profile != null)
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, profile, Collections.emptyList());
		else {
			User users = userRepository.findByUserId(userId);
			profile = new Profile();
			profile.setUserId(userId);
			profile.setFirstName(users.getName());
			Profile newProfile = profileRepository.save(profile);
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, newProfile, Collections.emptyList());
		}

	}

	public ApiResponse addProfile(ProfilePayload payload, Long userId) {
		try {
			Profile profile = profileRepository.findByUserId(userId);
			if (profile == null) {
				User users = userRepository.findByUserId(userId);

				profile = new Profile();
				profile.setUserId(users.getUserId());
			}
			profile.setFirstName(payload.getFirstName());
			profile.setAddress(payload.getAddress());;
			profile.setGender(payload.getGender());
			profile.setUserRole(payload.getUserRole());
			profile.setPhoneNumber(payload.getPhoneNumber());
			profile.setBusinessType(payload.getBusinessType());
			profile.setShopLocation(payload.getShopLocation());
			profile.setShopName(payload.getShopName());
			Profile newProfile = profileRepository.save(profile);
			return new ApiResponse(true, "SUCCESS", HttpStatus.SC_OK, newProfile, Collections.emptyList());

		} catch (Exception e) {

			return new ApiResponse(false, "ERROR", HttpStatus.SC_OK, "Exception while saving profile",
					Collections.emptyList());

		}
	}

}
