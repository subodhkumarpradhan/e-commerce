package com.javaexpress.repository;

import com.javaexpress.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByuserId(Long userId);
}
