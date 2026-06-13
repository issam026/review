package com.adg.review.dtos;

public class ReviewStats {

    private long gameId;
    private double averageRating;
    private long totalReviews;
    private String approvalLabel;

    public ReviewStats(long gameId, double averageRating,
                       long totalReviews, String approvalLabel) {
        this.gameId = gameId;
        this.averageRating = averageRating;
        this.totalReviews = totalReviews;
        this.approvalLabel = approvalLabel;
    }

    // Getters
    public long getGameId() {
        return gameId;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public long getTotalReviews() {
        return totalReviews;
    }

    public String getApprovalLabel() {
        return approvalLabel;
    }
}