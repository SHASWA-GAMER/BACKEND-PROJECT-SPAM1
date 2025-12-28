package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepo repo;

    public RoleServiceImpl(RoleRepo repo) {
        this.repo = repo;
    }
    //create
    public Role createRole(Role r){
        return repo.save(r);
    }
    //update
    public Role updateRole(Long roleId,Role updatedRole){
        Role rr=repo.findById(roleId).orElseThrow(()->new RuntimeException("Role not found"));
        rr.setRoleName(updatedRole.getRoleName());

        return repo.save(rr);
    }
    //delete
    public void deleteRole(Long roleId){
        if(!repo.existsById(roleId)){
            throw new RuntimeException("Role not found");
        }
        repo.deleteById(roleId);
    }


    public List<Role>getAllRoles(){
        List<Role>rrrr=repo.findAll();
        if(rrrr.isEmpty()){
            throw new RuntimeException("No role found");
        }else{
            return rrrr;
        }
    }

  // @Override
  // public List<Category>getAllCategories(){
  //  return categoryRepo.findAll();
  // }



    public Role getRoleById(Long id){
        Optional<Role>ss=repo.findById(id);
        if(ss.isPresent()){
            return ss.get();
        }else{
            // throw new RuntimeException("Not found");
            // return categoryRepo.findAllById(id).orElse(null);
            return null;
        }
    }

    public Page<Role> getPaginatedRoles(int page,int size){
        Pageable pageable=PageRequest.of(page,size);
        return repo.findAll(pageable); 
    }


    
}
