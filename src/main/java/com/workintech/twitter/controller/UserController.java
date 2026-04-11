package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.LoginRequestDto;
import com.workintech.twitter.dto.request.RegisterRequestDto;
import com.workintech.twitter.dto.response.UserResponseDto;
import com.workintech.twitter.service.UserService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<UserResponseDto> getAll() {

        return userService.getAll();
    }

    @GetMapping("/users/{id}")
    public UserResponseDto findById(@Positive @PathVariable("id") Long id) {

        return userService.findById(id);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@Validated @RequestBody RegisterRequestDto registerRequestDto) {

        return userService.register(registerRequestDto);
    }

    @PostMapping("/login")
    public UserResponseDto login(@Validated @RequestBody LoginRequestDto loginRequestDto) {

        return userService.login(loginRequestDto);
    }

    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Positive @PathVariable("id") Long id) {

        userService.deleteById(id);
    }
}
