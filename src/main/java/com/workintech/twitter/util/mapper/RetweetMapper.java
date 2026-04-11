package com.workintech.twitter.util.mapper;

import com.workintech.twitter.dto.request.RetweetRequestDto;
import com.workintech.twitter.dto.response.RetweetResponseDto;
import com.workintech.twitter.entity.Retweet;
import org.springframework.stereotype.Component;

@Component
public class RetweetMapper {


    public RetweetResponseDto toResponseDto(Retweet retweet) {
        return new RetweetResponseDto(
                retweet.getId(),
                retweet.getCreatedAt(),
                retweet.getUser().getId(),
                retweet.getUser().getUsername(),
                retweet.getTweet().getId()
        );
    }


    public Retweet toEntity(RetweetRequestDto retweetRequestDto) {

        Retweet retweet = new Retweet();

        return retweet;

    }


}