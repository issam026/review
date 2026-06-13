package com.adg.review.repositories;

import com.adg.review.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    Collection<Review> findByGameId(Long gameId);
}