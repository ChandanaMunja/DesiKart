package com.chandana.Desikart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chandana.Desikart.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
