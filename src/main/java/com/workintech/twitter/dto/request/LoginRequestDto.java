package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LoginRequestDto(

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 50)
        String username,

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(min = 6, max = 255)
        String password
) {
}
// kullanici giris icin gelen veri