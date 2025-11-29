package com.rr.admin.payload;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClothPayload {
	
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
	private LocalDateTime created_date;
	private LocalDateTime updated_date;
	
	private List<MultipartFile> productImageList;
	
	

}
