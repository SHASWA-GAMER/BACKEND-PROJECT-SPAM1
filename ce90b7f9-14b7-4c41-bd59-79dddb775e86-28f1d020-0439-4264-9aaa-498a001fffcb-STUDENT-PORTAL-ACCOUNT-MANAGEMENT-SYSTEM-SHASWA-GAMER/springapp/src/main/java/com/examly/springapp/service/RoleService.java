package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Role;

public interface RoleService {
    
    
    public Role createRole(Role r);

    public Role updateRole(Long roleId,Role updatedRole);
    public void deleteRole(Long roleId);
    public List<Role>getAllRoles();
    public Role getRoleById(Long id);
    public Page<Role> getPaginatedRoles(int page,int size);











    
    
}
