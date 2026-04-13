package com.gulak_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gulak_app.entity.Transaction;
import com.gulak_app.entity.User;
import com.gulak_app.entity.Wallet;
import com.gulak_app.repository.TransactionRepository;
import com.gulak_app.repository.UserRepository;
import com.gulak_app.repository.WalletRepository;
import com.gulak_app.dto.TransactionResponseDTO;
import com.gulak_app.dto.AnalyticsResponseDTO;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TransactionService {

    @Autowired
    private WalletService walletService;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRepository walletRepository;

    // ===========================
    // SEND MONEY (CORE METHOD)
    // ===========================
    public TransactionResponseDTO sendMoney(Long senderId, Long receiverId, Double amount, String category) {
    	System.out.println("Sender: " + senderId);
        System.out.println("Receiver: " + receiverId);
        System.out.println("Amount: " + amount);
        Wallet senderWallet = walletService.getWalletByUserId(senderId);
        Wallet receiverWallet = walletService.getWalletByUserId(receiverId);
        System.out.println("Sender Wallet: " + senderWallet);
        System.out.println("Receiver Wallet: " + receiverWallet);
        // ✅ CHECK WALLET EXISTS
        if (senderWallet == null || receiverWallet == null) {
            throw new RuntimeException("Wallet not found");
        }

        // ✅ HANDLE NULL BALANCE
        if (senderWallet.getBalance() == null) {
            senderWallet.setBalance(0.0);
        }

        if (receiverWallet.getBalance() == null) {
            receiverWallet.setBalance(0.0);
        }

        // ✅ CHECK BALANCE
        if (senderWallet.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // ✅ UPDATE BALANCE
        senderWallet.setBalance(senderWallet.getBalance() - amount);
        receiverWallet.setBalance(receiverWallet.getBalance() + amount);

        // ✅ SAVE WALLET
        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        // ✅ SAVE TRANSACTION
        Transaction transaction = new Transaction();
        transaction.setSenderId(senderId);
        transaction.setReceiverId(receiverId);
        transaction.setAmount(amount);
        transaction.setCategory(category);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        // ✅ CREATE RESPONSE DTO
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setSenderId(senderId);
        dto.setReceiverId(receiverId);
        dto.setAmount(amount);
        dto.setCategory(category);

        dto.setSenderName(
        	    senderWallet.getUser() != null ? senderWallet.getUser().getName() : "Unknown"
        	);

        	dto.setReceiverName(
        	    receiverWallet.getUser() != null ? receiverWallet.getUser().getName() : "Unknown"
        	);

        return dto;
    }

    // ===========================
    // SEND MONEY BY MOBILE
    // ===========================
    public TransactionResponseDTO sendMoneyByMobile(Long senderId, String mobile, Double amount, String category) {

        User receiver = userRepository.findByMobile(mobile);

        if (receiver == null) {
            throw new RuntimeException("Receiver not found");
        }

        return sendMoney(senderId, receiver.getId(), amount, category);
    }

    // ===========================
    // SEND MONEY BY UPI
    // ===========================
    public TransactionResponseDTO sendMoneyByUpi(Long senderId, String upiId, Double amount, String category) {

        User receiver = userRepository.findByUpiId(upiId);

        if (receiver == null) {
            throw new RuntimeException("Receiver not found");
        }

        return sendMoney(senderId, receiver.getId(), amount, category);
    }

    // ===========================
    // TRANSACTION HISTORY
    // ===========================
    public List<TransactionResponseDTO> getTransactionHistory(Long userId) {

        List<Transaction> transactions = transactionRepository.findBySenderId(userId);
        List<TransactionResponseDTO> responseList = new ArrayList<>();

        for (Transaction t : transactions) {

            TransactionResponseDTO dto = new TransactionResponseDTO();

            dto.setSenderId(t.getSenderId());
            dto.setReceiverId(t.getReceiverId());
            dto.setAmount(t.getAmount());
            dto.setCategory(t.getCategory());

            dto.setSenderName(walletService.getWalletByUserId(t.getSenderId()).getUser().getName());
            dto.setReceiverName(walletService.getWalletByUserId(t.getReceiverId()).getUser().getName());

            responseList.add(dto);
        }

        return responseList;
    }

    // ===========================
    // ANALYTICS (CATEGORY MAP)
    // ===========================
    public Map<String, Double> getSpendingByCategory(Long userId) {

        List<Transaction> transactions = transactionRepository.findBySenderId(userId);
        Map<String, Double> categoryMap = new HashMap<>();

        for (Transaction t : transactions) {
            categoryMap.put(
                t.getCategory(),
                categoryMap.getOrDefault(t.getCategory(), 0.0) + t.getAmount()
            );
        }

        return categoryMap;
    }

    // ===========================
    // ANALYTICS DTO (WITH NAME)
    // ===========================
    public AnalyticsResponseDTO getAnalytics(Long userId) {

        List<Transaction> transactions = transactionRepository.findBySenderId(userId);
        Map<String, Double> categoryMap = new HashMap<>();

        for (Transaction t : transactions) {
            categoryMap.put(
                t.getCategory(),
                categoryMap.getOrDefault(t.getCategory(), 0.0) + t.getAmount()
            );
        }

        Wallet wallet = walletService.getWalletByUserId(userId);

        AnalyticsResponseDTO dto = new AnalyticsResponseDTO();
        dto.setUserName(wallet.getUser().getName());
        dto.setSpending(categoryMap);

        return dto;
    }
    
}