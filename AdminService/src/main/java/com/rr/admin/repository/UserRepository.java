package com.rr.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.admin.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String email);

	User findByUserId(Long userId);
}
