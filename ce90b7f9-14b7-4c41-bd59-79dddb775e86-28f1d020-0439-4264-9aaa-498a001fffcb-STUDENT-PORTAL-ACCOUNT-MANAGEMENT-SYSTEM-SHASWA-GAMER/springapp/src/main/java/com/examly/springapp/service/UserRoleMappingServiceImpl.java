package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {
    private final UserRoleMappingRepo repo;

    public UserRoleMappingServiceImpl(UserRoleMappingRepo repo) {
        this.repo = repo;
    }

    public UserRoleMapping createUserRoleMapping(UserRoleMapping mapping) {
        return repo.save(mapping);
    }

    public List<UserRoleMapping> getAllUserRoleMappings() {
        return repo.findAll();
    }

    public UserRoleMapping getUserRoleMappingById(Long id) {
        Optional<UserRoleMapping> mapping = repo.findById(id);
        if (mapping.isEmpty()) {
            throw new RuntimeException("UserRoleMapping not found");
        }
        return mapping.get();
    }

    public UserRoleMapping updateUserRoleMapping(Long id, UserRoleMapping mapping) {
        if (repo.existsById(id)) {
            mapping.setId(id);
            return repo.save(mapping);
        }
        throw new RuntimeException("UserRoleMapping not found");
    }

    public boolean deleteUserRoleMapping(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<UserRoleMapping> getUserRoleMappingsByUserId(Long userId) {
        return repo.findByUser_Id(userId);
    }

    public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(Long userId, Long roleId) {
        Optional<UserRoleMapping> mapping = repo.findByUser_IdAndRole_Id(userId, roleId);
        if (mapping.isEmpty()) {
            throw new RuntimeException("UserRoleMapping not found");
        }
        return mapping.get();
    }
}
