package com.gulak_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gulak_app.entity.User;
import com.gulak_app.repository.TransactionRepository;
import com.gulak_app.repository.UserRepository;
import com.gulak_app.repository.WalletRepository;
import org.springframework.transaction.annotation.Transactional;
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletService walletService;  
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private WalletRepository walletRepository;
    
    // Register User
    public User registerUser(User user) {
        User savedUser = userRepository.save(user);

        // CREATE WALLET AUTOMATICALLY
        walletService.createWallet(savedUser);

        return savedUser;
    }
    public User updateMobile(Long userId, String mobile) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) return null;

        user.setMobile(mobile);

        return userRepository.save(user);
    }
    @Transactional
    public String deleteUser(Long userId) {

        if (!userRepository.existsById(userId)) {
            return "User not found";
        }

        // 🔥 STEP 1: delete transactions
        transactionRepository.deleteBySenderIdOrReceiverId(userId, userId);

        // 🔥 STEP 2: delete wallet
        walletRepository.deleteByUserId(userId);

        // 🔥 STEP 3: delete user
        userRepository.deleteById(userId);

        return "User deleted successfully";
    }
    public User updateUpi(Long userId, String upiId) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) return null;

        user.setUpiId(upiId);

        return userRepository.save(user);
    }
    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password);
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    // Get User by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    //search user
    public List<User> searchUsers(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }
}