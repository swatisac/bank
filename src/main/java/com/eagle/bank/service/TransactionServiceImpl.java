package com.eagle.bank.service;

import com.eagle.bank.dto.TransactionRequest;
import com.eagle.bank.dto.TransactionResponse;
import com.eagle.bank.entity.Account;
import com.eagle.bank.entity.Transaction;
import com.eagle.bank.exception.ForbiddenException;
import com.eagle.bank.exception.ResourceNotFoundException;
import com.eagle.bank.repository.AccountRepository;
import com.eagle.bank.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public TransactionResponse createTransaction(String accountId, String userId, TransactionRequest request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // Ownership check
        if (!account.getUserId().equals(userId)) {
            throw new ForbiddenException("You do not have access to this account");
        }

        Double amount = request.getAmount();
        Double newBalance;

        switch (request.getType().toLowerCase()) {
            case "deposit" -> newBalance = account.getBalance() + amount;

            case "withdrawal" -> {
                if (account.getBalance() < amount) {
                    throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Insufficient funds");
                }
                newBalance = account.getBalance() - amount;
            }

            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid transaction type");
        }

        // Update account balance
        account.setBalance(newBalance);
        accountRepository.save(account);

        // Save transaction
        Transaction transaction = new Transaction();
        transaction.setAccountId(accountId);
        transaction.setType(request.getType());
        transaction.setAmount(amount);
        transaction.setBalanceAfter(newBalance);

        Transaction saved = transactionRepository.save(transaction);

        // Response
        TransactionResponse response = new TransactionResponse();
        response.setTransactionId(saved.getTransactionId());
        response.setAccountId(saved.getAccountId());
        response.setType(saved.getType());
        response.setAmount(saved.getAmount());
        response.setBalanceAfter(saved.getBalanceAfter());

        return response;
    }

    @Override
    public List<TransactionResponse> getTransactionsForAccount(String accountId, String userId) {

        // 1. Account must exist → 404
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // 2. Ownership check → 403
        if (!account.getUserId().equals(userId)) {
            throw new ForbiddenException("You do not have access to this account");
        }

        // 3. Fetch transactions
        List<Transaction> transactions =
                transactionRepository.findByAccountId(accountId);

        // 4. Convert to DTO
        return transactions.stream().map(tx -> {
            TransactionResponse resp = new TransactionResponse();
            resp.setTransactionId(tx.getTransactionId());
            resp.setAccountId(tx.getAccountId());
            resp.setType(tx.getType());
            resp.setAmount(tx.getAmount());
            resp.setBalanceAfter(tx.getBalanceAfter());
            return resp;
        }).toList();
    }

    @Override
    public TransactionResponse getTransaction(String accountId, String transactionId, String userId) {

        // 1. Check account exists → 404
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // 2. Check ownership → 403
        if (!account.getUserId().equals(userId)) {
            throw new ForbiddenException("You do not have access to this account");
        }

        // 3. Fetch transaction by transactionId → 404 if not found
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        // 4. Ensure transaction belongs to account → 404 if mismatch
        if (!transaction.getAccountId().equals(accountId)) {
            throw new ResourceNotFoundException("Transaction not found for this account");
        }

        // 5. Build response
        TransactionResponse response = new TransactionResponse();
        response.setTransactionId(transaction.getTransactionId());
        response.setAccountId(transaction.getAccountId());
        response.setType(transaction.getType());
        response.setAmount(transaction.getAmount());
        response.setBalanceAfter(transaction.getBalanceAfter());

        return response;
    }


}
