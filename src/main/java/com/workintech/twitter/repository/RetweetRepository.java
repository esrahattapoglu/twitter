package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Retweet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RetweetRepository extends JpaRepository<Retweet, Long> {

    // retweet silinirken bu kişinin bu retweeti var mı kontrolü için
    Optional<Retweet> findByUserIdAndTweetId(Long userId, Long tweetId);

    // bir tweete kaç retweet atıldığını görmek için
    List<Retweet> findByTweetId(Long tweetId);
}
