package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.TweetPatchRequestDto;
import com.workintech.twitter.dto.request.TweetRequestDto;
import com.workintech.twitter.dto.response.TweetResponseDto;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.exception.UnauthorizedException;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.util.mapper.TweetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TweetServiceImpl implements TweetService {

    private final TweetRepository tweetRepository;
    private final TweetMapper tweetMapper;

    @Autowired
    public TweetServiceImpl(TweetRepository tweetRepository, TweetMapper tweetMapper) {
        this.tweetRepository = tweetRepository;
        this.tweetMapper = tweetMapper;
    }

    @Override
    public List<TweetResponseDto> getAll() {
        return tweetRepository
                .findAll()
                .stream()
                .map(tweetMapper::toResponseDto)
                .toList();
    }

    @Override
    public TweetResponseDto findById(Long id) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(id);
        if (optionalTweet.isPresent()) {
            return tweetMapper.toResponseDto(optionalTweet.get());
        }
        throw new NotFoundException("tweet not found, id: " + id);
    }

    @Override
    public List<TweetResponseDto> findByUserId(Long userId) {
        return tweetRepository
                .findByUserId(userId)
                .stream()
                .map(tweetMapper::toResponseDto)
                .toList();
    }

    @Override
    public TweetResponseDto create(TweetRequestDto tweetRequestDto, User currentUser) {
        Tweet tweet = tweetMapper.toEntity(tweetRequestDto);
        tweet.setUser(currentUser);
        tweet.setCreatedAt(LocalDateTime.now());
        tweetRepository.save(tweet);
        return tweetMapper.toResponseDto(tweet);
    }

    @Override
    public TweetResponseDto replaceOrCreate(Long id, TweetRequestDto tweetRequestDto, User currentUser) {
        Tweet tweet = tweetMapper.toEntity(tweetRequestDto);
        tweet.setUser(currentUser);

        Optional<Tweet> optionalTweet = tweetRepository.findById(id);
        if (optionalTweet.isPresent()) {
            tweet.setId(id);
            tweet.setCreatedAt(optionalTweet.get().getCreatedAt());
            tweetRepository.save(tweet);
            return tweetMapper.toResponseDto(tweet);
        }

        tweet.setCreatedAt(LocalDateTime.now());
        tweetRepository.save(tweet);
        return tweetMapper.toResponseDto(tweet);
    }

    @Override
    public TweetResponseDto update(Long id, TweetPatchRequestDto tweetPatchRequestDto) {
        Tweet tweetToUpdate = tweetRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("tweet not found, id: " + id));
        tweetMapper.updateEntity(tweetToUpdate, tweetPatchRequestDto);
        tweetRepository.save(tweetToUpdate);
        return tweetMapper.toResponseDto(tweetToUpdate);
    }

    @Override
    public void deleteById(Long id, User currentUser) {
        Tweet tweet = tweetRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("tweet not found, id: " + id));

        // sadece tweet sahibi silebilir
        if (!tweet.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("you are not allowed to delete this tweet");
        }
        tweetRepository.deleteById(id);
    }
}