package com.rr.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.admin.model.ClothItem;

public interface ClothRepositry extends JpaRepository<ClothItem, Long> {
	
	//List<ClothItem> findByCategory(String category);
	List<ClothItem> findByClothSubCategory(String clothCategory);
}
