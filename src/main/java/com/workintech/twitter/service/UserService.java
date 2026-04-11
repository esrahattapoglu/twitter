package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.LoginRequestDto;
import com.workintech.twitter.dto.request.RegisterRequestDto;
import com.workintech.twitter.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    List<UserResponseDto> getAll();
    UserResponseDto findById(Long id); // GET
    UserResponseDto register(RegisterRequestDto registerRequestDto); // POST
    UserResponseDto login(LoginRequestDto loginRequestDto); // POST
    void deleteById(Long id);
}
