package com.rr.admin.payload;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductPayload {

	private String productName;
	private String productSummary;
	private String productDetails;
	private String offers;

	private List<MultipartFile> productImageList;

}
