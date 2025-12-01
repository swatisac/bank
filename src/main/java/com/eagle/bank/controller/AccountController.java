package com.eagle.bank.controller;


import com.eagle.bank.dto.AccountRequest;
import com.eagle.bank.dto.AccountResponse;
import com.eagle.bank.dto.AccountUpdateRequest;
import com.eagle.bank.exception.NotFoundException;
import com.eagle.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody AccountRequest request,
            @RequestHeader("X-USER-ID") String userId) {

        AccountResponse response = accountService.createAccount(userId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> listAccounts(
            @RequestHeader("X-USER-ID") String userId) {

        List<AccountResponse> response = accountService.getAccountsByUserId(userId);
        if (response == null || response.isEmpty()) {
            throw new NotFoundException("No accounts found for userId: " + userId);
        }
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<AccountResponse> updateAccount(
            @PathVariable String accountId,
            @Valid @RequestBody AccountUpdateRequest request,
            @RequestHeader("X-USER-ID") String userId) {

        AccountResponse response = accountService.updateAccount(accountId, userId, request);

        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable String accountId,
            @RequestHeader("X-USER-ID") String userId) {

        accountService.deleteAccount(accountId, userId);
        return ResponseEntity.noContent().build();
    }
}
