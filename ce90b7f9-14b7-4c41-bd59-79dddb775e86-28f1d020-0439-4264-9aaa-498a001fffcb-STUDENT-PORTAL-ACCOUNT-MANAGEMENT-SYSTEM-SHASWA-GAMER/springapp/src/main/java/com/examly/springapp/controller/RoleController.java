package com.examly.springapp.controller;


import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import com.examly.springapp.service.RoleService;



@RestController
@RequestMapping("/api/roles")
public class RoleController {
    
    private final RoleService ser;

    
    public RoleController(RoleService ser) {
        this.ser = ser;
    }


  @PostMapping
  public ResponseEntity<Role> createRole(@RequestBody(required = false) Role c) {
    if (c == null || c.getRoleName() == null || c.getRoleName().trim().isEmpty()) {
      return ResponseEntity.status(400).build(); 
    }

    try {
      Role rr = ser.createRole(c);
      return ResponseEntity.status(201).body(rr);
    } catch (Exception e) {
      return ResponseEntity.status(400).build();
    }
  }


  @GetMapping
  public ResponseEntity<List<Role>>getAllRoles(){
    try{
      List<Role> cat=ser.getAllRoles();
      return ResponseEntity.status(HttpStatus.OK).body(cat);
    }
     catch(RuntimeException e)
      {
        return ResponseEntity.status(200).build();
      }
  }
  

  @GetMapping("/{id}")
  public ResponseEntity<Role>getRoleById(@PathVariable Long id){
   
    Role rr=ser.getRoleById(id);
    if(rr==null)
    {
      return ResponseEntity.status(204).build();
    }
    return ResponseEntity.status(200).body(rr);
  }

  


  @PutMapping("/{id}")
  public ResponseEntity<Role>updateRole(@PathVariable Long id, @RequestBody Role r){
      try{
        Role rrr=ser.updateRole(id,r);
        return ResponseEntity.status(200).body(rrr);
      }
      catch(RuntimeException e)
      {
        return ResponseEntity.status(204).build();
      }
      catch(Exception e)
      {
        return ResponseEntity.status(204).build();
      }
    
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable("id") Long roleId){
      try{
        ser.deleteRole(roleId);
        return ResponseEntity.status(204).build();
      }
      catch(Exception e)
      {
        return ResponseEntity.status(500).build();
      }
    }
  
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Role>>getRolePaginated(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size)

    {
      Page<Role>categoryPage =ser.getPaginatedRoles(page, size);
      if(categoryPage.isEmpty()){
        return ResponseEntity.status(404).build();
      }
      else{
        return ResponseEntity.status(200).body(categoryPage);
      }
    }

}