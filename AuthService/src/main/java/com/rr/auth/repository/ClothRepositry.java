package com.rr.auth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.auth.model.ClothItem;

public interface ClothRepositry extends JpaRepository<ClothItem, Long> {
	
	//List<ClothItem> findByCategory(String category);
	List<ClothItem> findByClothSubCategory(String clothCategory);
}
