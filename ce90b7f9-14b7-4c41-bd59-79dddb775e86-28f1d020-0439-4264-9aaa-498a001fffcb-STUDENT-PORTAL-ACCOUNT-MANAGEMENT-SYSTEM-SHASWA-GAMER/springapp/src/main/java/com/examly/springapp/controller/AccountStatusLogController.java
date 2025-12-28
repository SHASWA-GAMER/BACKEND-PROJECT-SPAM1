package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.service.AccountStatusLogService;

@RestController
@RequestMapping("/api/logs")
public class AccountStatusLogController {
    public final AccountStatusLogService ser;

    public AccountStatusLogController(AccountStatusLogService ser) {
        this.ser = ser;
    }

    @PostMapping
    public ResponseEntity<AccountStatusLog> createAccountStatusLog(@RequestBody AccountStatusLog a){
        AccountStatusLog ac=ser.createAccountStatusLog(a);
        return ResponseEntity.status(201).body(ac);
    }

    @GetMapping
    public ResponseEntity<List<AccountStatusLog>> getAllLogs(){
        try{
            List<AccountStatusLog> logs = ser.getAllAccountStatusLogs();
            return ResponseEntity.status(HttpStatus.OK).body(logs);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(200).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountStatusLog> getLogById(@PathVariable Long id){
        try{
            AccountStatusLog log = ser.getAccountStatusLogById(id);
            return ResponseEntity.status(200).body(log);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountStatusLog> updateLog(@PathVariable Long id, @RequestBody AccountStatusLog a){
        try{
            AccountStatusLog updated = ser.updateAccountStatusLog(id, a);
            return ResponseEntity.status(200).body(updated);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLog(@PathVariable Long id){
        try{
            ser.deleteAccountStatusLog(id);
            return ResponseEntity.status(204).build();
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
    }
}
