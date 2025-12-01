package com.eagle.bank.dto;

public class AccountRequest {

    private String accountType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;


    // Constructors
    public AccountRequest() {}

    public AccountRequest(String accountType, String name) {
        this.accountType = accountType;
        this.name = name;
    }

    // Getters and Setters
    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
