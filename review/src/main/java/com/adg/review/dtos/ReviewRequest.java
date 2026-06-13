package com.adg.review.dtos;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ReviewRequest {

    @NotNull(message = "Il gameId è obbligatorio")
    @Positive(message = "Il gameId deve essere un valore positivo")
    private Long gameId;

    @Min(value = 1, message = "Il voto deve essere almeno 1")
    @Max(value = 5, message = "Il voto non può superare 5")
    private int rating;

    @Size(max = 500, message = "Il commento non può superare i 500 caratteri")
    private String comment;
}