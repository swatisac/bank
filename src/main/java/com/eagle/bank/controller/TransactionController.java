package com.eagle.bank.controller;


import com.eagle.bank.dto.TransactionRequest;
import com.eagle.bank.dto.TransactionResponse;
import com.eagle.bank.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/accounts/{accountId}/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @PathVariable String accountId,
            @Valid @RequestBody TransactionRequest request,
            @RequestHeader("X-USER-ID") String userId) {

        TransactionResponse response = transactionService.createTransaction(accountId, userId, request);
        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> listTransactions(
            @PathVariable String accountId,
            @RequestHeader("X-USER-ID") String userId) {

        List<TransactionResponse> response =
                transactionService.getTransactionsForAccount(accountId, userId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransaction(
            @PathVariable String accountId,
            @PathVariable String transactionId,
            @RequestHeader("X-USER-ID") String userId) {

        TransactionResponse response = transactionService.getTransaction(accountId, transactionId, userId);
        return ResponseEntity.ok(response);
    }




}
