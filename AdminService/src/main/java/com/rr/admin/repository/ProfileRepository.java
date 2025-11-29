package com.rr.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.admin.model.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

	Profile findByProfileId(Long profileId);

	Profile findByUserId(Long userId);

}