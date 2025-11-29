package com.rr.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rr.auth.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
