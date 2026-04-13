package com.gulak_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gulak_app.entity.Wallet;
import com.gulak_app.entity.User;
import com.gulak_app.repository.WalletRepository;
import com.gulak_app.dto.WalletResponseDTO;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    // Create wallet for user
    public Wallet createWallet(User user) {
        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setBalance(0.0);
        return walletRepository.save(wallet);
    }

    // Get wallet by userId
    public Wallet getWalletByUserId(Long userId) {
        return walletRepository.findByUserId(userId).orElse(null);
    }

    // Add money
    public Wallet addMoney(Long userId, Double amount) {
        Wallet wallet = getWalletByUserId(userId);
        if (wallet != null) {
            wallet.setBalance(wallet.getBalance() + amount);
            return walletRepository.save(wallet);
        }
        return null;
    }
    
    public WalletResponseDTO getWalletDetails(Long userId) {

        Wallet wallet = getWalletByUserId(userId);

        if (wallet == null) return null;

        WalletResponseDTO dto = new WalletResponseDTO();

        dto.setUserId(userId);
        dto.setUserName(wallet.getUser().getName());
        dto.setBalance(wallet.getBalance());

        return dto;
    }
}