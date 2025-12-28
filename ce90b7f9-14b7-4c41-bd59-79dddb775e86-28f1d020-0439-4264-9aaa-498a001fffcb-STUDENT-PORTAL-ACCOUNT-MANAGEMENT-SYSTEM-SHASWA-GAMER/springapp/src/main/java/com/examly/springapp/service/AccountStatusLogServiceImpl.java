package com.examly.springapp.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    private final AccountStatusLogRepo repo;

    public AccountStatusLogServiceImpl(AccountStatusLogRepo repo) {
        this.repo = repo;
    }

    public AccountStatusLog createAccountStatusLog(AccountStatusLog a) {
        return repo.save(a);
    }

    public List<AccountStatusLog> getAllAccountStatusLogs() {
        List<AccountStatusLog> ac = repo.findAll();
        if (ac.isEmpty()) {
            throw new RuntimeException("AccountStatusLog not found");
        }
        return ac;
    }

    public AccountStatusLog getAccountStatusLogById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("AccountStatusLog not found"));
    }

    public AccountStatusLog updateAccountStatusLog(Long id, AccountStatusLog a) {
        AccountStatusLog existing = repo.findById(id).orElseThrow(() -> new RuntimeException("AccountStatusLog not found"));
        existing.setUserAccount(a.getUserAccount());
        existing.setOldStatus(a.getOldStatus());
        existing.setNewStatus(a.getNewStatus());
        existing.setChangedAt(a.getChangedAt());
        existing.setChangedBy(a.getChangedBy());
        return repo.save(existing);
    }

    public void deleteAccountStatusLog(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("AccountStatusLog not found");
        }
        repo.deleteById(id);
    }
}
