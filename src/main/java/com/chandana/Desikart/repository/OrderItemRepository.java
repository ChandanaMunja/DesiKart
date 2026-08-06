package com.chandana.Desikart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chandana.Desikart.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
