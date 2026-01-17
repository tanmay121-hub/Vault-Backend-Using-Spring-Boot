package com.learn.vault.controller;

import com.learn.vault.dto.TransferRequest;
import com.learn.vault.entity.Account;
import com.learn.vault.entity.TransactionHistory;
import com.learn.vault.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/create")
    public Account createAcc(@RequestBody Account account){
        return accountService.createAccount(account.getOwnerName(),account.getBalance());
    }

    @PostMapping("/transfer")
    public String transferMoney(@RequestBody @Valid TransferRequest request){
        accountService.transferAccount(request.getFromAccId(), request.getToAccId(),request.getAmount());
        return "Transfer Success";
    }
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id){
        return accountService.getStudent(id);
    }

    @GetMapping("{id}/transactions")
    public List<TransactionHistory> getTransactionHistoryById(Long accountId){
        return accountService.getTransactionHistoryById(accountId);
    }

}
