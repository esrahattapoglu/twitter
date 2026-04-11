package com.workintech.twitter.controller;

import com.workintech.twitter.dto.request.CommentPatchRequestDto;
import com.workintech.twitter.dto.request.CommentRequestDto;
import com.workintech.twitter.dto.response.CommentResponseDto;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.service.CommentService;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping
    public List<CommentResponseDto> getAll() {
        return commentService.getAll();
    }

    @GetMapping("/{id}")
    public CommentResponseDto findById(@Positive @PathVariable("id") Long id) {
        return commentService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDto create(
            @Validated @RequestBody CommentRequestDto commentRequestDto,
            @AuthenticationPrincipal User currentUser) {
        return commentService.create(commentRequestDto, currentUser);
    }

    @PutMapping("/{id}")
    public CommentResponseDto replaceOrCreate(
            @Positive @PathVariable("id") Long id,
            @Validated @RequestBody CommentRequestDto commentRequestDto,
            @AuthenticationPrincipal User currentUser) {
        return commentService.replaceOrCreate(id, commentRequestDto, currentUser);
    }
    

    @PatchMapping("/{id}")
    public CommentResponseDto update(
            @Positive @PathVariable("id") Long id,
            @Validated @RequestBody CommentPatchRequestDto commentPatchRequestDto) {
        return commentService.update(id, commentPatchRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Positive @PathVariable("id") Long id,
            @AuthenticationPrincipal User currentUser) {
        commentService.deleteById(id, currentUser);
    }
}