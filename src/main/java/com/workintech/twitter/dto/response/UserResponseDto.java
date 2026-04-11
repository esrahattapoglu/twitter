package com.workintech.twitter.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record UserResponseDto(
        Long id,
        String username,
        String email,

        @JsonProperty("created_at")
        LocalDateTime createdAt
) {
}
