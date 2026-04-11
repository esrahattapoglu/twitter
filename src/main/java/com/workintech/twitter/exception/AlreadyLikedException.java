package com.workintech.twitter.exception;

import org.springframework.http.HttpStatus;

public class AlreadyLikedException extends TwitterException {

    public AlreadyLikedException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
// ayni tweete iki kez like atildiginda 400