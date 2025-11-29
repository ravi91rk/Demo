package com.rr.auth.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClothDto {
	
	private String clothName;
	private String clothMaterialType;
	private String clothCategory;
	private String clothSubCategory;
	private String clothColors;
	private String clothSize;
	private Integer clothStock;
	private BigDecimal clothSellingPrice;
	private BigDecimal clothOfferPrice;
	private String clothDescription;
	private String image;
	private String image1;
	private String image2;
	private String image3;
	private String image4;

}
