package com.chandana.Desikart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chandana.Desikart.model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
