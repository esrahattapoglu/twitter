package com.workintech.twitter.util.mapper;

import com.workintech.twitter.dto.request.CommentPatchRequestDto;
import com.workintech.twitter.dto.request.CommentRequestDto;
import com.workintech.twitter.dto.response.CommentResponseDto;
import com.workintech.twitter.entity.Comment;
import org.springframework.stereotype.Component;

// yorum entity ve dto dönüşümlerini yöneten sınıf

@Component
public class CommentMapper{


    public CommentResponseDto toResponseDto(Comment comment) {

        return new CommentResponseDto(
                comment.getId(),
                comment.getContent(),
                comment.getCreatedAt(),
                comment.getUser().getId(),
                comment.getUser().getUsername(),
                comment.getTweet().getId()
        );

    }


    public Comment toEntity(CommentRequestDto commentRequestDto) {

        Comment comment = new Comment();
        comment.setContent(commentRequestDto.content());

        return comment;

    }


    public void updateEntity(Comment comment, CommentPatchRequestDto commentPatchRequestDto) {

        if (commentPatchRequestDto.content() != null)
            comment.setContent(commentPatchRequestDto.content());
    }


}

