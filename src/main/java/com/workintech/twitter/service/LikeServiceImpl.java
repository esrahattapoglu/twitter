package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.LikeRequestDto;
import com.workintech.twitter.dto.response.LikeResponseDto;
import com.workintech.twitter.entity.Like;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.AlreadyLikedException;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.repository.LikeRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.util.mapper.LikeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private TweetRepository tweetRepository;

    @Autowired
    private LikeMapper likeMapper;

    @Override
    public List<LikeResponseDto> getAll() {
        return likeRepository
                .findAll()
                .stream()
                .map(likeMapper::toResponseDto)
                .toList();
    }

    @Override
    public LikeResponseDto like(LikeRequestDto likeRequestDto, User currentUser) {
        // tweetin var olup olmadıgı kontrol edilir
        Tweet tweet = tweetRepository
                .findById(likeRequestDto.tweetId())
                .orElseThrow(() -> new NotFoundException("tweet not found"));

        // ayni tweete iki kez like atılamaz
        Optional<Like> existingLike = likeRepository
                .findByUserIdAndTweetId(currentUser.getId(), likeRequestDto.tweetId());
        if (existingLike.isPresent()) {
            throw new AlreadyLikedException("you already liked this tweet");
        }

        Like like = likeMapper.toEntity(likeRequestDto);
        like.setUser(currentUser);
        like.setTweet(tweet);
        likeRepository.save(like);
        return likeMapper.toResponseDto(like);
    }

    @Override
    public void dislike(Long tweetId, User currentUser) {
        // like var mi kontrol edilir
        Like like = likeRepository
                .findByUserIdAndTweetId(currentUser.getId(), tweetId)
                .orElseThrow(() -> new NotFoundException("like not found"));
        likeRepository.deleteById(like.getId());
    }
}