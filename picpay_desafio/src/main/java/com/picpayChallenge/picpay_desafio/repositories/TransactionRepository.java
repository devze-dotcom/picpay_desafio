package com.picpayChallenge.picpay_desafio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.picpayChallenge.picpay_desafio.domain.transaction.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    
}