package com.rr.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.admin.model.JewelryItem;


public interface JewelryItemRepository extends JpaRepository<JewelryItem, Long>{
	
	List<JewelryItem> findByCategory(String category);
}
