package com.rr.auth.payload;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class JeweleryPayload {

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
	    private LocalDateTime created_date;
	    private LocalDateTime updated_date;
	    private List<MultipartFile> productImageList;
}
