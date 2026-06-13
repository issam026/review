package com.adg.review.responses;

import java.time.Instant;

public class LoginResponse {

    private final String token;
    private final Instant expiresAt;

    public LoginResponse(String token, long expirationMs) {
        this.token = token;
        this.expiresAt = Instant.now().plusMillis(expirationMs);
    }

    public String getToken() {
        return token;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}