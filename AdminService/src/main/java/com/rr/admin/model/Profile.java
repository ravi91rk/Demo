package com.rr.admin.model;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profile")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

	@Id
    @SequenceGenerator(
        name = "profile_id",
        sequenceName = "profile_id",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "profile_id")
    @Column(name = "profile_id")
	private Long profileId;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "first_name", length = 100, nullable = false)
	private String firstName;

	@Column(name = "address", length = 255)
	private String address;
	
	@Column(name = "gender", length = 20)
	private String gender;
	
	@Column(name = "userRole", length = 20)
	private String UserRole;
	
	@Column(name = "phoneNumber", length = 20)
	private String phoneNumber;
	
	
	@Column(name = "businessType", length = 20)
	private String businessType;
	
	@Column(name = "ShopLocation", length = 20)
	private String shopLocation;
	
	@Column(name = "shop_name", length = 150)
	private String shopName;

	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "creation_date", updatable = false)
	private Date creationDate;

	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "last_updated_date")
	private Date lastUpdatedDate;
}
