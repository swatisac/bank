package com.eagle.bank.dto;


import lombok.Data;

@Data
public class AccountResponse {

    private String accountId;
    private String accountType;
    private String currency;
    private String userId;

}
