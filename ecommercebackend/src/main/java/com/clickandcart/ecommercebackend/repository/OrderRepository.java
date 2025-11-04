package com.clickandcart.ecommercebackend.repository;


import com.clickandcart.ecommercebackend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}