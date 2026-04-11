package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.RetweetRequestDto;
import com.workintech.twitter.dto.response.RetweetResponseDto;
import com.workintech.twitter.entity.Retweet;
import com.workintech.twitter.entity.Tweet;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.exception.UnauthorizedException;
import com.workintech.twitter.repository.RetweetRepository;
import com.workintech.twitter.repository.TweetRepository;
import com.workintech.twitter.util.mapper.RetweetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RetweetServiceImpl implements RetweetService {

    @Autowired
    private RetweetRepository retweetRepository;

    @Autowired
    private TweetRepository tweetRepository;

    @Autowired
    private RetweetMapper retweetMapper;

    @Override
    public List<RetweetResponseDto> getAll() {
        return retweetRepository
                .findAll()
                .stream()
                .map(retweetMapper::toResponseDto)
                .toList();
    }

    @Override
    public RetweetResponseDto retweet(RetweetRequestDto retweetRequestDto, User currentUser) {
        // tweetin var olup olmadigi kontrol edilir
        Tweet tweet = tweetRepository
                .findById(retweetRequestDto.tweetId())
                .orElseThrow(() -> new NotFoundException("tweet not found"));

        Retweet retweet = retweetMapper.toEntity(retweetRequestDto);
        retweet.setUser(currentUser);
        retweet.setTweet(tweet);
        retweet.setCreatedAt(LocalDateTime.now());
        retweetRepository.save(retweet);
        return retweetMapper.toResponseDto(retweet);
    }

    @Override
    public void deleteById(Long id, User currentUser) {
        Retweet retweet = retweetRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("retweet not found, id: " + id));

        // sadece retweet sahibi silebilir
        if (!retweet.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException("you are not allowed to delete this retweet");
        }
        retweetRepository.deleteById(id);
    }
}