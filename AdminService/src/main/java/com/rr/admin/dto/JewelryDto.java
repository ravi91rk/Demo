package com.rr.admin.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class JewelryDto 
{
	  private String jewelryName;
	    private String category;
	    private String subcategory;
	    private String materialType;
	    private String metalPurity;
	    private BigDecimal weight;
	    private BigDecimal sellingPrice;
	    private BigDecimal offerPrice;
	    private Integer stockQuantity;
	    private String description;
	    private String certification;
	    private String image;
		private String image1;
		private String image2;
		private String image3;
		private String image4;
}
