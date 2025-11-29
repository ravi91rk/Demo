package com.rr.admin.payload;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfilePayload {

	private String firstName;
	private String address;
	private String gender;
	private String userRole;
	private String phoneNumber;
	private String businessType;
	private String shopLocation;
	private String shopName;

}
