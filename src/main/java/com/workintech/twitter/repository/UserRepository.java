package com.workintech.twitter.repository;

import com.workintech.twitter.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    //loginde kullanıcıyı username ile bulmak için
    Optional<User> findByUsername(String username);

    // aynı email ile kayıt olunmasın diye kontrol için
    Optional<User> findByEmail(String email);


}