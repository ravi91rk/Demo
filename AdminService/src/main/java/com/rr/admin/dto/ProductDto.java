package com.rr.admin.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDto {

	private String productName;
	private String productSummary;
	private String productDetails;
	private String offers;

	private String image;
	private String image1;
	private String image2;
	private String image3;
	private String image4;
	private Double productRating;

	private String productComment;

	private Integer productVotes;

	private Date creationDate;

	private Date lastUpdatedDate;

}
