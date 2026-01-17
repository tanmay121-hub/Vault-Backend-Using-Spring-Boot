package com.learn.vault.repository;

import com.learn.vault.entity.TransactionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionHistory,Long> {
    List<TransactionHistory> findByAccountId(Long accountId);
}
