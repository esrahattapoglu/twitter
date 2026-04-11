package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.TweetPatchRequestDto;
import com.workintech.twitter.dto.request.TweetRequestDto;
import com.workintech.twitter.dto.response.TweetResponseDto;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.service.TweetService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tweet")
public class TweetController {

    @Autowired
    private TweetService tweetService;

    @GetMapping
    public List<TweetResponseDto> getAll() {
        return tweetService.getAll();
    }

    @GetMapping("/findById")
    public TweetResponseDto findById(@Positive @RequestParam("id") Long id) {
        return tweetService.findById(id);
    }

    @GetMapping("/findByUserId")
    public List<TweetResponseDto> findByUserId(@Positive @RequestParam("userId") Long userId) {
        return tweetService.findByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TweetResponseDto create(
            @Validated @RequestBody TweetRequestDto tweetRequestDto,
            @AuthenticationPrincipal User currentUser) {

        return tweetService.create(tweetRequestDto, currentUser);
    }

    @PutMapping("/{id}")
    public TweetResponseDto replaceOrCreate(
            @Positive @PathVariable("id") Long id,
            @Validated @RequestBody TweetRequestDto tweetRequestDto,
            @AuthenticationPrincipal User currentUser) {
        return tweetService.replaceOrCreate(id, tweetRequestDto, currentUser);
    }

    @PatchMapping("/{id}")
    public TweetResponseDto update(
            @Positive @PathVariable("id") Long id,
            @Validated @RequestBody TweetPatchRequestDto tweetPatchRequestDto) {
        return tweetService.update(id, tweetPatchRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Positive @PathVariable("id") Long id,
            @AuthenticationPrincipal User currentUser) {
        tweetService.deleteById(id, currentUser);
    }
}