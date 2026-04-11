package com.workintech.twitter.util.mapper;

import com.workintech.twitter.dto.request.TweetPatchRequestDto;
import com.workintech.twitter.dto.request.TweetRequestDto;
import com.workintech.twitter.dto.response.TweetResponseDto;
import com.workintech.twitter.entity.Tweet;
import org.springframework.stereotype.Component;


@Component
public class TweetMapper {


    public TweetResponseDto toResponseDto(Tweet tweet) {

        return new TweetResponseDto(
                tweet.getId(),
                tweet.getContent(),
                tweet.getCreatedAt(),
                tweet.getUser().getId(),
                tweet.getUser().getUsername()
        );

    }

    public Tweet toEntity(TweetRequestDto tweetRequestDto) {
        Tweet tweet = new Tweet();
        tweet.setContent(tweetRequestDto.content());

        return tweet;


    }

    public void updateEntity(Tweet tweet, TweetPatchRequestDto tweetPatchRequestDto) {

        if (tweetPatchRequestDto.content() != null)
            tweet.setContent(tweetPatchRequestDto.content());
    }



}