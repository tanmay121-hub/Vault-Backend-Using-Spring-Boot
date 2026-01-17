package com.learn.vault.service;

import com.learn.vault.entity.Account;
import com.learn.vault.entity.TransactionHistory;
import com.learn.vault.enums.TransactionType;
import com.learn.vault.repository.AccountRepository;
import com.learn.vault.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public Account createAccount(String ownername, BigDecimal initalBalance){
        Account account = new Account();
        account.setOwnerName(ownername);
        account.setBalance(initalBalance);
        return  accountRepository.save(account);
    }

    @Transactional
    public void transferAccount(Long fromId, Long toId,BigDecimal amount){
        Account fromAccount = accountRepository.findById(fromId).orElseThrow(()-> new RuntimeException("Sender Not Found"));
        Account toAccount = accountRepository.findById(toId).orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (fromAccount.getBalance().compareTo(amount)< 0 ){
            throw new RuntimeException("Insufficient funds");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));

        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        // CREATE AUDIT RECORDS
        TransactionHistory sender = new TransactionHistory();
        sender.setAccountId(fromAccount.getId());
        sender.setTransactionType(TransactionType.TRANSFER_OUT);
        sender.setAmount(amount);
        sender.setTimestamp(LocalDateTime.now());


        TransactionHistory receiver = new TransactionHistory();
        receiver.setAccountId(toAccount.getId());
        receiver.setTransactionType(TransactionType.TRANSFER_IN);
        receiver.setAmount(amount);
        receiver.setTimestamp(LocalDateTime.now());

        transactionRepository.save(sender);
        transactionRepository.save(receiver);


    }

    public Account getStudent(Long id){
        return accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));

    }

    public List<TransactionHistory> getTransactionHistoryById(Long accountId){
        return transactionRepository.findByAccountId(accountId);
    }

}
