package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.RetweetRequestDto;
import com.workintech.twitter.dto.response.RetweetResponseDto;
import com.workintech.twitter.entity.User;

import java.util.List;

public interface RetweetService {

    List<RetweetResponseDto> getAll();
    RetweetResponseDto retweet(RetweetRequestDto retweetRequestDto, User currentUser);
    void deleteById(Long id, User currentUser);
}