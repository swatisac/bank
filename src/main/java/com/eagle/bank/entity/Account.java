package com.eagle.bank.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

@Data
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @UuidGenerator
    @Column(name = "account_id", updatable = false, nullable = false)
    private String accountId;

    @Column(nullable = false)
    private String accountType;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String sortCode;

    @Column(nullable = false)
    private Double balance = 0.0;
}
