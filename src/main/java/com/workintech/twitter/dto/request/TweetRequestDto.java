package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record TweetRequestDto(
        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 280)
        String content

) {}


// tweet olusturma ve güncelleme icin gelen veri