package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.CommentPatchRequestDto;
import com.workintech.twitter.dto.request.CommentRequestDto;
import com.workintech.twitter.dto.response.CommentResponseDto;
import com.workintech.twitter.entity.Comment;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.exception.UnauthorizedException;
import com.workintech.twitter.repository.CommentRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.util.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;


    @Autowired
    private TweetRepository tweetRepository;

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public List<CommentResponseDto> getAll() {
        return commentRepository
                .findAll()
                .stream()
                .map(commentMapper::toResponseDto)
                .toList();
    }

    @Override
    public CommentResponseDto findById(Long id) {
        Optional<Comment> optionalComment = commentRepository.findById(id);
        if (optionalComment.isPresent()) {
            return commentMapper.toResponseDto(optionalComment.get());
        }
        throw new NotFoundException("comment not found, id: " + id);
    }

    @Override
    public CommentResponseDto create(CommentRequestDto commentRequestDto, User currentUser) {
        // tweetin var olup olmadigi kontrol edilir
        Tweet tweet = tweetRepository
                .findById(commentRequestDto.tweetId())
                .orElseThrow(() -> new NotFoundException("tweet not found"));

        Comment comment = commentMapper.toEntity(commentRequestDto);
        comment.setUser(currentUser);
        comment.setTweet(tweet);
        comment.setCreatedAt(LocalDateTime.now());
        commentRepository.save(comment);
        return commentMapper.toResponseDto(comment);
    }

    @Override
    public CommentResponseDto replaceOrCreate(Long id, CommentRequestDto commentRequestDto, User currentUser) {
        Tweet tweet = tweetRepository
                .findById(commentRequestDto.tweetId())
                .orElseThrow(() -> new NotFoundException("tweet not found"));

        Comment comment = commentMapper.toEntity(commentRequestDto);
        comment.setUser(currentUser);
        comment.setTweet(tweet);

        Optional<Comment> optionalComment = commentRepository.findById(id);
        if (optionalComment.isPresent()) {
            comment.setId(id);
            comment.setCreatedAt(optionalComment.get().getCreatedAt());
            commentRepository.save(comment);
            return commentMapper.toResponseDto(comment);
        }

        comment.setCreatedAt(LocalDateTime.now());
        commentRepository.save(comment);
        return commentMapper.toResponseDto(comment);
    }

    @Override
    public CommentResponseDto update(Long id, CommentPatchRequestDto commentPatchRequestDto) {
        Comment commentToUpdate = commentRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("comment not found, id: " + id));
        commentMapper.updateEntity(commentToUpdate, commentPatchRequestDto);
        commentRepository.save(commentToUpdate);
        return commentMapper.toResponseDto(commentToUpdate);
    }

    @Override
    public void deleteById(Long id, User currentUser) {
        Comment comment = commentRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("comment not found, id: " + id));

        // sadece yorum sahibi veya tweet sahibi silebilir
        if (!comment.getUser().getId().equals(currentUser.getId()) &&
                !comment.getTweet().getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("you are not allowed to delete this comment");
        }
        commentRepository.deleteById(id);
    }
}