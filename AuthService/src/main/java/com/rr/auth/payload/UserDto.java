package com.rr.auth.payload;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDto {

	private String name;

	private String email;

	private String role;

	private String password;

}
