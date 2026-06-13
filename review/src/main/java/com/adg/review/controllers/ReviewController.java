package com.adg.review.controllers;

import com.adg.review.dtos.ReviewRequest;
import com.adg.review.dtos.ReviewStats;
import com.adg.review.entities.Review;
import com.adg.review.services.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.adg.review.dtos.VoteRequest;
import java.util.Collection;

@RestController
@RequestMapping("/views")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // POST /views/reviews → 201 + Review
    @PostMapping("/reviews")
    public ResponseEntity<Review> writeReview(
            @RequestHeader("Authorization") String authorization,
            @Valid @RequestBody ReviewRequest request) {

        Review saved = reviewService.saveReview(authorization, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /views/games/{gameId}/reviews → 200 + List<Review>
    @GetMapping("/games/{gameId}/reviews")
    public ResponseEntity<Collection<Review>> getReviewsByGame(
            @PathVariable long gameId) {

        return ResponseEntity.ok(reviewService.getReviewsByGame(gameId));
    }

    // GET /views/games/{gameId}/stats → 200 + ReviewStats
    @GetMapping("/games/{gameId}/stats")
    public ResponseEntity<ReviewStats> getGameStats(
            @PathVariable long gameId) {

        return ResponseEntity.ok(reviewService.getStats(gameId));
    }

    // POST /views/reviews/{reviewId}/vote → 200 + Review aggiornata
    @PostMapping("/reviews/{reviewId}/vote")
    public ResponseEntity<Review> voteReview(
            @RequestHeader("Authorization") String authorization,
            @PathVariable long reviewId,
            @Valid @RequestBody VoteRequest voteRequest) {

        return ResponseEntity.ok(reviewService.voteReview(reviewId, voteRequest.getIsHelpful()));
    }
}