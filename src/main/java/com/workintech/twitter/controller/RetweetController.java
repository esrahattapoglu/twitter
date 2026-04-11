package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.RetweetRequestDto;
import com.workintech.twitter.dto.response.RetweetResponseDto;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.service.RetweetService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/retweet")
public class RetweetController {

    @Autowired
    private RetweetService retweetService;

    @GetMapping
    public List<RetweetResponseDto> getAll() {
        return retweetService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RetweetResponseDto retweet(
            @Validated @RequestBody RetweetRequestDto retweetRequestDto,
            @AuthenticationPrincipal User currentUser) {
        return retweetService.retweet(retweetRequestDto, currentUser);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Positive @PathVariable("id") Long id,
            @AuthenticationPrincipal User currentUser) {
        retweetService.deleteById(id, currentUser);
    }
}