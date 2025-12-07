package com.picpayChallenge.picpay_desafio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.picpayChallenge.picpay_desafio.dtos.TransactionDTO;
import com.picpayChallenge.picpay_desafio.repositories.TransactionRepository;

@Service
public class TransactionService {
    @Autowired
    private UserService userService;

    @Autowired
    private TransactionRepository repository;

    public void createTransaction(TransactionDTO transaction){
        
    }
}
