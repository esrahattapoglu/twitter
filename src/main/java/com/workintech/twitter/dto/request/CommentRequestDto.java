package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record CommentRequestDto(
        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 500)
        String content,

        @NotNull
        Long tweetId

) {}


