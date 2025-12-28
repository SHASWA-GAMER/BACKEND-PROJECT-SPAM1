package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    private final UserAccountRepo repo;

    public UserAccountServiceImpl(UserAccountRepo repo) {
        this.repo = repo;
    }
  
    public UserAccount createUserAccount(UserAccount userAccount) {
        return repo.save(userAccount);
    }

    public List<UserAccount> getAllUserAccount() {
        List<UserAccount> users = repo.findAll();
        if (users.isEmpty()) {
            throw new RuntimeException("UserAccount not found");
        }
        return users;
    }

    public UserAccount getUserAccountById(Long id) {
        Optional<UserAccount> user = repo.findById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("UserAccount not found");
        }
        return user.get();
    }

    @Override
    public UserAccount updateUserAccount(Long id, UserAccount userAccount) {
        Optional<UserAccount> existing = repo.findById(id);
        if (existing.isEmpty()) {
            throw new RuntimeException("UserAccount not found");
        }
        userAccount.setId(id);
        return repo.save(userAccount);
    }

    public void deleteUserAccount(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("UserAccount not found");
        }
        repo.deleteById(id);
    }

    public UserAccount findByUsername(String username) {
        Optional<UserAccount> user = repo.findByUsername(username);
        if (user.isEmpty()) {
            throw new RuntimeException("UserAccount not found");
        }
        return user.get();
    }

    
    public UserAccount findByEmail(String email) {
        Optional<UserAccount> user = repo.findByEmail(email);
        if (user.isEmpty()) {
            throw new RuntimeException("UserAccount not found");
        }
        return user.get();
    }
}
