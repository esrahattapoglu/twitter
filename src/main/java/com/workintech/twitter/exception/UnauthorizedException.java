package com.workintech.twitter.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends TwitterException {

    public UnauthorizedException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}
// yetkisiz islem yapildiginda   403
