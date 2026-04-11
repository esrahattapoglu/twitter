package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.*;

public record RegisterRequestDto(

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(max = 50)
        String username,

        @NotNull
        @NotBlank
        @NotEmpty
        @Email
        @Size(max = 100)
        String email,

        @NotNull
        @NotBlank
        @NotEmpty
        @Size(min = 6, max = 255)
        String password
) {
}
// kullanici kayit icin gelen veri