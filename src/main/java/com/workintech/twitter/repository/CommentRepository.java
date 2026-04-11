package com.workintech.twitter.repository;

import com.workintech.twitter.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // bir tweete ait tüm yorumları getirmek için
    List<Comment> findByTweetId(Long tweetId);

    // bir kullanıcının tum yorumlarını getirmek için
    List<Comment> findByUserId(Long userId);

}
