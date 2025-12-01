package com.eagle.bank.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionRequest {

    @NotNull(message = "Transaction type is required")
    private String type; // "deposit" or "withdrawal"

    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @Positive(message = "currency must be provided")
    private String currency;

    @Positive(message = "reference must be provided")
    private String reference;

}
