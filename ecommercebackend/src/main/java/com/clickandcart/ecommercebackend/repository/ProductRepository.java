package com.clickandcart.ecommercebackend.repository;

import com.clickandcart.ecommercebackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom queries if needed, e.g., List<Product> findByCategory(String category);
}