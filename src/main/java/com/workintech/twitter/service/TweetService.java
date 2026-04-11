package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetPatchRequestDto;
import com.workintech.twitter.dto.request.TweetRequestDto;
import com.workintech.twitter.dto.response.TweetResponseDto;
import com.workintech.twitter.entity.User;

import java.util.List;

public interface TweetService {

    List<TweetResponseDto> getAll();
    TweetResponseDto findById(Long id);
    List<TweetResponseDto> findByUserId(Long userId);
    TweetResponseDto create(TweetRequestDto tweetRequestDto, User currentUser);
    TweetResponseDto replaceOrCreate(Long id, TweetRequestDto tweetRequestDto, User currentUser);
    TweetResponseDto update(Long id, TweetPatchRequestDto tweetPatchRequestDto);
    void deleteById(Long id, User currentUser);
}