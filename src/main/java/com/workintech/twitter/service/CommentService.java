package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentPatchRequestDto;
import com.workintech.twitter.dto.request.CommentRequestDto;
import com.workintech.twitter.dto.response.CommentResponseDto;
import com.workintech.twitter.entity.User;

import java.util.List;

public interface CommentService {

    List<CommentResponseDto> getAll();
    CommentResponseDto findById(Long id);
    CommentResponseDto create(CommentRequestDto commentRequestDto, User currentUser);
    CommentResponseDto replaceOrCreate(Long id, CommentRequestDto commentRequestDto, User currentUser);
    CommentResponseDto update(Long id, CommentPatchRequestDto commentPatchRequestDto);
    void deleteById(Long id, User currentUser);
}