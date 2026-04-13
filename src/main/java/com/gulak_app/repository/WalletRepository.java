package com.gulak_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gulak_app.entity.Wallet;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

    Optional<Wallet> findByUserId(Long userId);
    void deleteByUserId(Long userId);
}