package com.eagle.bank.service;


import com.eagle.bank.dto.TransactionRequest;
import com.eagle.bank.dto.TransactionResponse;

import java.util.List;

public interface TransactionService {
    TransactionResponse createTransaction(String accountId, String userId, TransactionRequest request);
    List<TransactionResponse> getTransactionsForAccount(String accountId, String userId);
    TransactionResponse getTransaction(String accountId, String transactionId, String userId);

}
