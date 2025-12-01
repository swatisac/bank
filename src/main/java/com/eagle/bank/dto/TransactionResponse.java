package com.eagle.bank.dto;

import lombok.Data;

@Data
public class TransactionResponse {

    private String transactionId;
    private String accountId;
    private String type;      // deposit / withdrawal
    private Double amount;
    private Double balanceAfter; // updated account balance
}
