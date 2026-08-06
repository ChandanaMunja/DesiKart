package com.chandana.Desikart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chandana.Desikart.model.FoodItem;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}
