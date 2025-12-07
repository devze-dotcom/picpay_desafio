package com.picpayChallenge.picpay_desafio.domain.user;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name="users") //Cria uma entidade respectiva a classe no banco de dados
@Table(name = "users") //Cria uma tabela respectiva a entidade no banco de dados
@Getter          //Gera os Getters e os Setter da classe - loombok
@Setter
@AllArgsConstructor //Gera todo construtor que vai receber os parametros da classe
@EqualsAndHashCode(of = "id") // Chave 


public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String firstName;
    private String nameLast;

    @Column(unique = true)
    private String document;

    @Column(unique = true)
    private String email;

    private String password;

    private BigDecimal balance;


    @Enumerated(EnumType.STRING)
    private UserType  usertype;
}
