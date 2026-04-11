package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotNull;

public record RetweetRequestDto(
        @NotNull
        Long tweetId

) {}
