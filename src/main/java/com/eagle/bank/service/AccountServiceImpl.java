package com.eagle.bank.service;


import com.eagle.bank.dto.AccountRequest;
import com.eagle.bank.dto.AccountResponse;
import com.eagle.bank.dto.AccountUpdateRequest;
import com.eagle.bank.entity.Account;
import com.eagle.bank.exception.ForbiddenException;
import com.eagle.bank.exception.NotFoundException;
import com.eagle.bank.exception.ResourceNotFoundException;
import com.eagle.bank.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponse createAccount(String userId, AccountRequest request) {

        Account account = new Account();
        account.setUserId(userId);
        account.setSortCode("20-12-34");
        account.setAccountType(request.getAccountType());
        account.setCurrency("GBP");

        Account saved = accountRepository.save(account);

        return toResponse(saved);
    }

    @Override
    public List<AccountResponse> getAccountsByUserId(String userId) {
        return accountRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private AccountResponse toResponse(Account account) {
        AccountResponse resp = new AccountResponse();
        resp.setAccountId(account.getAccountId());
        resp.setUserId(account.getUserId());
        resp.setAccountType(account.getAccountType());
        resp.setCurrency(account.getCurrency());
        return resp;
    }

    @Override
    public AccountResponse updateAccount(String accountId, String userId, AccountUpdateRequest request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new NotFoundException("Account not found"));

        // Check ownership
        if (!account.getUserId().equals(userId)) {
            throw new ForbiddenException("You do not have access to this account");
        }

        // Perform the update
        account.setAccountType(request.getAccountType());
       // account.setCurrency(request.getCurrency());

        Account updated = accountRepository.save(account);

        return toResponse(updated);
    }

    @Override
    public void deleteAccount(String accountId, String userId) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // Check ownership
        if (!account.getUserId().equals(userId)) {
            throw new ForbiddenException("You do not have access to delete this account");
        }

        accountRepository.delete(account);
    }


}


