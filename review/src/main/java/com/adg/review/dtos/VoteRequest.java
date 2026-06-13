package com.adg.review.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequest {

    @NotNull(message = "Il campo isHelpful è obbligatorio")
    private Boolean isHelpful;
}
