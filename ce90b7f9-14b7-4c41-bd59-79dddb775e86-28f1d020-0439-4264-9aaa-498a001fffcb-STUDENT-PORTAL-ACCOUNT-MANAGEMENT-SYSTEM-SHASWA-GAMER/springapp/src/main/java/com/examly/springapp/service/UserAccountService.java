package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.UserAccount;

public interface UserAccountService {

    public UserAccount createUserAccount(UserAccount r);
    public List<UserAccount> getAllUserAccount();
    public UserAccount getUserAccountById(Long id);
    public UserAccount updateUserAccount(Long id, UserAccount userAccount);
    public void deleteUserAccount(Long id);
    public UserAccount findByUsername(String username);
    public UserAccount findByEmail(String email);
}
