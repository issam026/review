package com.adg.review.dtos;

import com.adg.review.entities.User;

public class UserResponseDto {

    private final Long id;
    private final String email;
    private final String fullName;

    public UserResponseDto(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.fullName = user.getFullName();
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }
}
