package com.bankapp.bankcode.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bankapp.bankcode.entity.Account;
import com.bankapp.bankcode.entity.Transaction;
import com.bankapp.bankcode.entity.User;
import com.bankapp.bankcode.repository.AccountRepository;
import com.bankapp.bankcode.repository.TransactionRepository;
import com.bankapp.bankcode.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    // ✅ Get all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // ✅ Get all accounts
    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    // ✅ Get all transactions
    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    // ✅ Delete user
    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);
        return "User deleted successfully";
    }

    // ✅ Delete account
    @DeleteMapping("/account/{id}")
    public String deleteAccount(@PathVariable Long id) {
        accountRepo.deleteById(id);
        return "Account deleted successfully";
    }

    // ✅ Delete transaction
    @DeleteMapping("/transaction/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        transactionRepo.deleteById(id);
        return "Transaction deleted successfully";
    }
}