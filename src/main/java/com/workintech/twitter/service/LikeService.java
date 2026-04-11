package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.LikeRequestDto;
import com.workintech.twitter.dto.response.LikeResponseDto;
import com.workintech.twitter.entity.User;

import java.util.List;

public interface LikeService {

    List<LikeResponseDto> getAll();
    LikeResponseDto like(LikeRequestDto likeRequestDto, User currentUser);
    void dislike(Long tweetId, User currentUser);
}