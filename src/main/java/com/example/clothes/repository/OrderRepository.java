package com.example.clothes.repository;

import com.example.clothes.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  OrderRepository extends JpaRepository<Order, Long> {
}
