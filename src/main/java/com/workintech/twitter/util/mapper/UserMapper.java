package com.workintech.twitter.util.mapper;

import com.workintech.twitter.dto.request.RegisterRequestDto;
import com.workintech.twitter.dto.response.UserResponseDto;
import com.workintech.twitter.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {


    public UserResponseDto toResponseDto(User user) {

        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getCreatedAt()
        );

    }


    public User toEntity(RegisterRequestDto registerRequestDto) {
        User user = new User();
        user.setUsername(registerRequestDto.username());
        user.setEmail(registerRequestDto.email());
        user.setPassword(registerRequestDto.password());

        return user;


    }

    public void updateEntity(User user, RegisterRequestDto registerRequestDto) {

        if (registerRequestDto.username() != null)
            user.setUsername(registerRequestDto.username());

        if (registerRequestDto.email() != null)
            user.setEmail(registerRequestDto.email());

        if (registerRequestDto.password() != null)
            user.setPassword(registerRequestDto.password());
    }



}
