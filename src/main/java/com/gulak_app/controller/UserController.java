package com.gulak_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gulak_app.entity.User;
import com.gulak_app.service.UserService;
import com.gulak_app.service.WalletService;
import com.gulak_app.service.TransactionService;
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private WalletService walletService;
    
    @Autowired
    private TransactionService transactionService;

    // Add money to wallet
    @PostMapping("/add-money/{userId}")
    public Object addMoney(@PathVariable Long userId, @RequestParam Double amount) {
        return walletService.addMoney(userId, amount);
    }
    // Register User
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }
    
    // Send Money API
    @PostMapping("/send-money")
    public Object sendMoney(
            @RequestParam Long senderId,
            @RequestParam Long receiverId,
            @RequestParam Double amount,
            @RequestParam String category) {

        return transactionService.sendMoney(senderId, receiverId, amount, category);
    }
    
    //send money using mobile number
    @PostMapping("/send-money-mobile")
    public Object sendMoneyByMobile(
            @RequestParam Long senderId,
            @RequestParam String mobile,
            @RequestParam Double amount,
            @RequestParam String category) {

        return transactionService.sendMoneyByMobile(senderId, mobile, amount, category);
    }
    //sending money by UPI
    @PostMapping("/send-money-upi")
    public Object sendMoneyByUpi(
            @RequestParam Long senderId,
            @RequestParam String upiId,
            @RequestParam Double amount,
            @RequestParam String category) {

        return transactionService.sendMoneyByUpi(senderId, upiId, amount, category);
    }
    //updating mobile number
    @PostMapping("/update-mobile")
    public Object updateMobile(
            @RequestParam Long userId,
            @RequestParam String mobile) {

        return userService.updateMobile(userId, mobile);
    }
    //UPDATING UPI
    @PostMapping("/update-upi")
    public Object updateUpi(
            @RequestParam Long userId,
            @RequestParam String upiId) {

        return userService.updateUpi(userId, upiId);
    }
    @PostMapping("/login")
    public User login(@RequestParam String email, @RequestParam String password) {
        return userService.login(email, password);
    }
    // Get User by ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    
    //search user by name
    @GetMapping("/search")
    public Object searchUsers(@RequestParam String name) {
        return userService.searchUsers(name);
    }
    //FOR ANALYSIS
    @GetMapping("/analytics/{userId}")
    public Object getAnalytics(@PathVariable Long userId) {
        return transactionService.getAnalytics(userId);
    }
    //GET WALLET DETAIL OF A USER
    @GetMapping("/wallet/{userId}")
    public Object getWallet(@PathVariable Long userId) {
        return walletService.getWalletDetails(userId);
    }
    @GetMapping("/transactions/{userId}")
    public Object getTransactions(@PathVariable Long userId) {
        return transactionService.getTransactionHistory(userId);
    }
    //QR
    @GetMapping("/qr/{userId}")
    public String getQr(@PathVariable Long userId) {

        User user = userService.getUserById(userId);

        return user.getUpiId(); // QR = UPI ID
    }
    
    @GetMapping("/all")
    public Object getAllUsers() {
        return userService.getAllUsers();
    }
    
    @DeleteMapping("/delete/{userId}")
    public Object deleteUser(@PathVariable Long userId) {
        return userService.deleteUser(userId);
    }
    
    
 
}