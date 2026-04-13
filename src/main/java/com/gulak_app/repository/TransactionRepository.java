package com.gulak_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gulak_app.entity.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySenderIdOrReceiverId(Long senderId, Long receiverId);
    List<Transaction> findBySenderId(Long senderId);
    void deleteBySenderIdOrReceiverId(Long senderId, Long receiverId);
}