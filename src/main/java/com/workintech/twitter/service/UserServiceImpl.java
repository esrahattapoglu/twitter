package com.workintech.twitter.service;

import com.workintech.twitter.dto.request.LoginRequestDto;
import com.workintech.twitter.dto.request.RegisterRequestDto;
import com.workintech.twitter.dto.response.UserResponseDto;
import com.workintech.twitter.entity.Role;
import com.workintech.twitter.entity.User;
import com.workintech.twitter.exception.NotFoundException;
import com.workintech.twitter.exception.TwitterException;
import com.workintech.twitter.repository.RoleRepository;
import com.workintech.twitter.repository.UserRepository;
import com.workintech.twitter.util.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<UserResponseDto> getAll() {

        return userRepository
                .findAll()
                .stream()
                .map(userMapper::toResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto findById(Long id) {

        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isPresent()) {
            return userMapper.toResponseDto(optionalUser.get());
        }

        throw new NotFoundException("user not found, id: " + id);
    }

    @Override
    public UserResponseDto register(RegisterRequestDto registerRequestDto) {

        // ayni username ile kayit olamaz
        if (userRepository.findByUsername(registerRequestDto.username()).isPresent()) {
            throw new TwitterException("username already exists", HttpStatus.BAD_REQUEST);
        }

        // ayni email ile kayit olamaz
        if (userRepository.findByEmail(registerRequestDto.email()).isPresent()) {
            throw new TwitterException("email already exists", HttpStatus.BAD_REQUEST);
        }

        User user = userMapper.toEntity(registerRequestDto);
        // sifre hashlenerek kaydedilir
        user.setPassword(passwordEncoder.encode(registerRequestDto.password()));
        user.setCreatedAt(LocalDateTime.now());

        // user rolunü veritabanindan bul ve ata
        Role role = roleRepository.getByAuthority("USER");
        user.getRoles().add(role);

        userRepository.save(user);

        return userMapper.toResponseDto(user);
    }

    @Override
    public UserResponseDto login(LoginRequestDto loginRequestDto) {

        // kullanici adi ile kullanici bulunur
        User user = userRepository
                .findByUsername(loginRequestDto.username())
                .orElseThrow(() -> new NotFoundException("user not found"));

        // sifre bcrypt ile kontrol edilir
        if (!passwordEncoder.matches(loginRequestDto.password(), user.getPassword())) {
            throw new NotFoundException("invalid password");
        }

        return userMapper.toResponseDto(user);
    }

    @Override
    public void deleteById(Long id) {

        userRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("user not found, id: " + id));

        userRepository.deleteById(id);
    }
}

