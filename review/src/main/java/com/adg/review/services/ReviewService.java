package com.adg.review.services;

import com.adg.review.dtos.ReviewRequest;
import com.adg.review.dtos.ReviewStats;
import com.adg.review.entities.Review;
import com.adg.review.repositories.ReviewRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;


@Service
public class ReviewService {

    private static final NavigableMap<Double, String> RATING_LABELS = new TreeMap<>(Map.of(
            0.0, "Negative",
            2.5, "Miste",
            3.5, "Molto Positive",
            4.5, "Overwhelmingly Positive"
    ));

    private final ReviewRepository reviewRepository;
    private final JwtService jwtService;
    // Aggiungi questi quando integri gRPC e Kafka:
    // private final LibraryGrpcClient libraryGrpcClient;
    // private final ReviewKafkaProducer kafkaProducer;

    public ReviewService(ReviewRepository reviewRepository, JwtService jwtService) {
        this.reviewRepository = reviewRepository;
        this.jwtService = jwtService;
    }

    // POST /reviews
    public Review saveReview(String bearerToken, ReviewRequest request) {

        // 1. Estrai username dal JWT
        String token = bearerToken.replace("Bearer ", "");
        String username = jwtService.extractUsername(token);

        // 2. TODO: verifica possesso via gRPC (da fare con Manuel)
        // boolean owns = libraryGrpcClient.verifyOwnership(username, request.getGameId());
        // if (!owns) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Gioco non posseduto");

        // 3. Crea l'entity tramite costruttore (username dal token, non dal body)
        Review review = new Review(
                request.getGameId(),
                username,
                request.getRating(),
                request.getComment()
        );

        Review saved = reviewRepository.save(review);

        // 4. TODO: notifica Kafka al Negozio (da fare con Ennio)
        // kafkaProducer.sendStatsUpdate(request.getGameId(), calcAverage(request.getGameId()));

        return saved;
    }

    // GET /games/{gameId}/reviews
    public Collection<Review> getReviewsByGame(long gameId) {
        return reviewRepository.findByGameId(gameId);
    }

    // GET /games/{gameId}/stats
    public ReviewStats getStats(long gameId) {
        Collection<Review> reviews = reviewRepository.findByGameId(gameId);

        double avg = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);

        String label = RATING_LABELS.floorEntry(avg).getValue();

        return new ReviewStats(gameId, avg, (long) reviews.size(), label);
    }

    // POST /reviews/{reviewId}/vote
    public Review voteReview(long reviewId, boolean isHelpful) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Recensione non trovata"));

        if (isHelpful) review.addHelpfulVote();
        else           review.addUnhelpfulVote();

        return reviewRepository.save(review);
    }
}