package com.eagle.bank.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountUpdateRequest {

    @NotBlank(message = "Account type is required")
    private String accountType;

    @NotBlank(message = "Name")
    private String name;
}

