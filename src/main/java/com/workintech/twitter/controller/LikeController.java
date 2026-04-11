package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LikeRequestDto;
import com.workintech.twitter.dto.response.LikeResponseDto;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.service.LikeService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LikeController {

    @Autowired
    private LikeService likeService;

    @GetMapping("/like")
    public List<LikeResponseDto> getAll() {
        return likeService.getAll();
    }

    @PostMapping("/like")
    @ResponseStatus(HttpStatus.CREATED)
    public LikeResponseDto like(
            @Validated @RequestBody LikeRequestDto likeRequestDto,
            @AuthenticationPrincipal User currentUser) {
        return likeService.like(likeRequestDto, currentUser);
    }

    @PostMapping("/dislike")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dislike(
            @Positive @RequestParam("tweetId") Long tweetId,
            @AuthenticationPrincipal User currentUser) {
        likeService.dislike(tweetId, currentUser);
    }
}