package com.adg.review.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long gameId;
    private String username;
    private int rating;
    private String comment;
    private int helpfulVotes = 0;
    private int unhelpfulVotes = 0;
    private LocalDateTime createdAt;

    public Review(long gameId, String username, int rating, String comment) {
        this.gameId = gameId;
        this.username = username;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = LocalDateTime.now();
    }

    public void addHelpfulVote() {
        this.helpfulVotes++;
    }

    public void addUnhelpfulVote() {
        this.unhelpfulVotes++;
    }
}