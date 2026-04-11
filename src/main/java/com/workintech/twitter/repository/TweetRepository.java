package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Tweet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TweetRepository extends JpaRepository<Tweet, Long> {

    // bir kullanıcının tüm tweetlerini getirmek için:

    List<Tweet> findByUserId(Long userId);
}