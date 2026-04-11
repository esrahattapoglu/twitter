package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotNull;

public record LikeRequestDto(
        @NotNull
        Long tweetId

) {}
