package com.eagle.bank.service;

import com.eagle.bank.dto.AccountRequest;
import com.eagle.bank.dto.AccountResponse;
import com.eagle.bank.dto.AccountUpdateRequest;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(String userId, AccountRequest request);
    List<AccountResponse> getAccountsByUserId(String userId);
    AccountResponse updateAccount(String accountId, String userId, AccountUpdateRequest request);
    void deleteAccount(String accountId, String userId);


}
