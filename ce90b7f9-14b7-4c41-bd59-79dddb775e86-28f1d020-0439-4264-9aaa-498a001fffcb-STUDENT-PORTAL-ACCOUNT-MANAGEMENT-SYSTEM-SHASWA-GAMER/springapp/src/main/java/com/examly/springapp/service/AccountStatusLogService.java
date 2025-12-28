package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.AccountStatusLog;
public interface AccountStatusLogService {


    public AccountStatusLog createAccountStatusLog(AccountStatusLog a);

    public List<AccountStatusLog> getAllAccountStatusLogs();
    public AccountStatusLog getAccountStatusLogById(Long id);
    public AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog a);
    public void deleteAccountStatusLog(Long id);

    
}
