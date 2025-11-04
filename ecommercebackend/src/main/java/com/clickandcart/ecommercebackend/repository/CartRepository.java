package com.clickandcart.ecommercebackend.repository;



import com.clickandcart.ecommercebackend.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {}