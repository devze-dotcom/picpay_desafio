package com.picpayChallenge.picpay_desafio.services;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.picpayChallenge.picpay_desafio.domain.user.User;
import com.picpayChallenge.picpay_desafio.domain.user.UserType;
import com.picpayChallenge.picpay_desafio.repositories.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;


    public void validateTransaction(User sender, BigDecimal amount) throws Exception {
        if (sender.getUsertype() == UserType.MERCHANT){
            throw new Exception("Usuario do tipo logista nao pode realizar transacoes");
        }

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new Exception("Saldo insuficiente para realizar a transacao");
        }


    }
    
    public User findUserById(Long id) throws Exception {
        return this.repository.findUserById(id).orElseThrow(() -> new Exception("Usuario nao encontrado"));
    }
    
    public void saveUser(User user) {
        this.repository.save(user);
    }
}
