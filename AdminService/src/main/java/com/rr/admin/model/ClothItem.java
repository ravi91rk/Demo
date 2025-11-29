package com.rr.admin.model;

import java.math.BigDecimal;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "CLOTH_ITEMS")
public class ClothItem {

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cloth_seq")
    @SequenceGenerator(name = "cloth_seq", sequenceName = "cloth_seq", allocationSize = 1)
    @Column(name = "CLOTH_ID")
    private Long clothId;
	
	@Column(name = "user_id", nullable = false)
	private String userId;
	
	@Column(name = "CLOTH_NAME", nullable = false, length = 255)
	private String clothName;
	
    @Column(name = "CLOTH_MATERIALTYPE", nullable = false, length = 100)
	private String clothMaterialType;
    
    @Column(name = "CLOTH_CATEGORY", length = 100)
	private String clothCategory;
    
    @Column(name = "CLOTH_SUBCATEGORY", length = 100)
	private String clothSubCategory;
    
    @Column(name = "CLOTH_COLOR", length = 100)
	private String clothColors;
    
    @Column(name = "cloth_Size", length = 100)
	private String clothSize;
    
    @Column(name = "CLOTH_STOCK", nullable = false)
	private Integer clothStock;
	
	@Column(name = "CLOTH_SELLINGPRICE", nullable = false, precision = 10, scale = 2)
	private BigDecimal clothSellingPrice;
	
	@Column(name = "CLOTH_OFFERPRICE", nullable = false, precision = 10, scale = 2)
	private BigDecimal clothOfferPrice;
	
	@Column(name = "CLOTH_DESCRIPTION")
	private String clothDescription;
	
	@Lob
	@Column(columnDefinition = "CLOB")
	private String clothImage;
	@Lob
	@Column(columnDefinition = "CLOB")
	private String clothImage1;
	@Lob
	@Column(columnDefinition = "CLOB")
	private String clothImage2;
	@Lob
	@Column(columnDefinition = "CLOB")
	private String clothImage3;
	@Lob
	@Column(columnDefinition = "CLOB")
	private String clothImage4;
}
