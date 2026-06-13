package com.adg.review.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ReviewKafkaProducer {

    private static final Logger log = LoggerFactory.getLogger(ReviewKafkaProducer.class);
    private static final String TOPIC = "review-stats-updated";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ReviewKafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendStatsUpdate(long gameId, double averageRating) {
        String payload = String.format(
                "{\"gameId\": %d, \"averageRating\": %.2f}",
                gameId, averageRating
        );
        kafkaTemplate.send(TOPIC, String.valueOf(gameId), payload);
        log.info("[Kafka] Inviato aggiornamento stats per gameId={}, averageRating={}", gameId, averageRating);
    }
}