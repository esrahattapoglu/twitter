package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {

    // bir kullanıcının bir tweete like atıp atmdiğini kontrol etmek için
    Optional<Like> findByUserIdAndTweetId(Long userId, Long tweetId);

    // bir tweete ait tum likelari getirmek için
    List<Like> findByTweetId(Long tweetId);
}