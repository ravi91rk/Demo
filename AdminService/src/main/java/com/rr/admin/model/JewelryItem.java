package com.rr.admin.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "JEWELRY_ITEMS") 
public class JewelryItem 
{
	 @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "jewelry_seq")
	    @SequenceGenerator(name = "jewelry_seq", sequenceName = "JEWELRY_SEQ", allocationSize = 1)
	    @Column(name = "JEWELRY_ID")
	    private Long jewelryId;

	    @Column(name = "user_id", nullable = false)
		private String userId;

	    @Column(name = "JEWELRY_NAME", nullable = false, length = 255)
	    private String jewelryName;

	    @Column(name = "CATEGORY", nullable = false, length = 100)
	    private String category;

	    @Column(name = "SUBCATEGORY", length = 100)
	    private String subcategory;

	    @Column(name = "MATERIAL_TYPE", length = 100)
	    private String materialType;

	    @Column(name = "METAL_PURITY", length = 50)
	    private String metalPurity;

	    @Column(name = "WEIGHT", precision = 10, scale = 2)
	    private BigDecimal weight;

	    @Column(name = "SELLING_PRICE", nullable = false, precision = 10, scale = 2)
	    private BigDecimal sellingPrice;
	  
	    @Column(name = "OFFER_PRICE", nullable = false, precision = 10, scale = 2)
	    private BigDecimal offerPrice;

	    @Column(name = "STOCK_QUANTITY")
	    private Integer stockQuantity;

	    @Column(name = "DESCRIPTION")
	    private String description;
	    
	    @Lob
		@Column(columnDefinition = "CLOB")
		private String jewelryImage;

		@Lob
		@Column(columnDefinition = "CLOB")
		private String jewelryImage1;

		@Lob
		@Column(columnDefinition = "CLOB")
		private String jewelryImage2;
		@Lob
		@Column(columnDefinition = "CLOB")
		private String jewelryImage3;
		@Lob
		@Column(columnDefinition = "CLOB")
		private String jewelryImage4;

	    
	    @Column(name = "CERTIFICATION",length = 100)
	    private String certification;

	    @CreationTimestamp
		@Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "CREATED_date",updatable = false)
	    private LocalDateTime created_date;

	    @UpdateTimestamp
		@Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "UPDATED_date")
	    private LocalDateTime updated_date;

		

}
