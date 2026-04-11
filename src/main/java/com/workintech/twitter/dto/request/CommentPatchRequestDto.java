package com.workintech.twitter.dto.request;

import jakarta.validation.constraints.Size;

public record CommentPatchRequestDto(
        @Size(max = 500)
        String content
) {
}

