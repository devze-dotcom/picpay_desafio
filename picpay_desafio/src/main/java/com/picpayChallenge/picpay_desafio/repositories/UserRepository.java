package com.picpayChallenge.picpay_desafio.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.picpayChallenge.picpay_desafio.domain.user.User;

public interface UserRepository extends JpaRepository<User, Long> {
       
    
    Optional<User> findUserByDocument(String document);
    Optional<User> findUserById(Long id);
}
