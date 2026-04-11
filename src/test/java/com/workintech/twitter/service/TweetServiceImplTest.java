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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;


@ExtendWith(MockitoExtension.class)
class TweetServiceImplTest {


    private TweetService tweetService;

    @Mock
    private TweetRepository tweetRepository;

    @Mock
    private TweetMapper tweetMapper;

    @BeforeEach
    void setUp() {
        tweetService = new TweetServiceImpl(tweetRepository, tweetMapper);
    }

    // test 1
    @DisplayName("tüm tweetleri getirince repository.findAll çağrılmalı")
    @Test
    void getAll_shouldCallRepositoryFindAll() {
        tweetService.getAll();
        verify(tweetRepository).findAll();
    }

    // test2
    @DisplayName("var olan id ile tweet bulunabilmeli")
    @Test
    void findById_shouldReturnTweet_whenTweetExists() {

        Tweet tweet = new Tweet();
        tweet.setId(1L);
        tweet.setContent("test tweet");

        TweetResponseDto responseDto = new TweetResponseDto(
                1L, "test tweet", LocalDateTime.now(), 1L, "testuser"
        );
        given(tweetRepository.findById(1L)).willReturn(Optional.of(tweet));
        given(tweetMapper.toResponseDto(tweet)).willReturn(responseDto);
        TweetResponseDto result = tweetService.findById(1L);
        assertNotNull(result);
        assertEquals(1L, result.id());
    }

    // test 3
    @DisplayName("olmayan id ile tweet aranınca NotFoundException fırlatmalı")
    @Test
    void findById_shouldThrowNotFoundException_whenTweetNotExists() {
        given(tweetRepository.findById(99L)).willReturn(Optional.empty());
        assertThatThrownBy(() -> tweetService.findById(99L))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("tweet not found");
    }

    // test 4
    @DisplayName("tweet oluşturulunca repository.save çağrılmalı")
    @Test
    void create_shouldSaveTweet() {
        TweetRequestDto requestDto = new TweetRequestDto("yeni tweet");

        User currentUser = new User();
        currentUser.setId(1L);
        currentUser.setUsername("testuser");

        Tweet tweet = new Tweet();
        tweet.setContent("yeni tweet");

        TweetResponseDto responseDto = new TweetResponseDto(
                1L, "yeni tweet", LocalDateTime.now(), 1L, "testuser"
        );

        given(tweetMapper.toEntity(requestDto)).willReturn(tweet);
        given(tweetMapper.toResponseDto(tweet)).willReturn(responseDto);
        TweetResponseDto result = tweetService.create(requestDto, currentUser);
        verify(tweetRepository).save(tweet);
        assertNotNull(result);
    }

    // test 5
    @DisplayName("tweet silinince repository.deleteById çağrılmalı")
    @Test
    void deleteById_shouldDeleteTweet_whenUserIsOwner() {

        User currentUser = new User();
        currentUser.setId(1L);

        Tweet tweet = new Tweet();
        tweet.setId(1L);
        tweet.setUser(currentUser); // tweet bu kullanıcıya ait

        given(tweetRepository.findById(1L)).willReturn(Optional.of(tweet));
        tweetService.deleteById(1L, currentUser);
        verify(tweetRepository).deleteById(1L);
    }

    // test 6
    @DisplayName("tweet sahibi olmayan kullanıcı silmeye çalışınca UnauthorizedException fırlatmalı")
    @Test
    void deleteById_shouldThrowUnauthorizedException_whenUserIsNotOwner() {
        User owner = new User();
        owner.setId(1L);

        User otherUser = new User();
        otherUser.setId(2L);

        Tweet tweet = new Tweet();
        tweet.setId(1L);
        tweet.setUser(owner);
        given(tweetRepository.findById(1L)).willReturn(Optional.of(tweet));

        assertThatThrownBy(() -> tweetService.deleteById(1L, otherUser))
                .isInstanceOf(UnauthorizedException.class)
                .hasMessageContaining("you are not allowed");

        verify(tweetRepository, never()).deleteById(1L);
    }

    // test 7
    @DisplayName("olmayan tweet silinmeye çalışılınca NotFoundException fırlatmalı")
    @Test
    void deleteById_shouldThrowNotFoundException_whenTweetNotExists() {
        User currentUser = new User();
        currentUser.setId(1L);

        given(tweetRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> tweetService.deleteById(99L, currentUser))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("tweet not found");
    }
}
