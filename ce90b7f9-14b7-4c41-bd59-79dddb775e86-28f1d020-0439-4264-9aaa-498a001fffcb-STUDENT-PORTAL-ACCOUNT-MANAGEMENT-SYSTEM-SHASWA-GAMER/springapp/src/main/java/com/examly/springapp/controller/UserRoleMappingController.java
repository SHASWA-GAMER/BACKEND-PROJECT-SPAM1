// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.boot.web.server.MimeMappings.Mapping;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.UserRoleMapping;
// import com.examly.springapp.service.UserRoleMappingService;
// import com.examly.springapp.service.UserRoleMappingServiceImpl;



// @RestController
// @RequestMapping("/api/userRoleMappings")
// public class UserRoleMappingController {

//     private final UserRoleMappingServiceImpl ser;

//     public UserRoleMappingController(UserRoleMappingServiceImpl ser) {
//         this.ser = ser;
//     }
//     @PostMapping
//     public ResponseEntity<UserRoleMapping>createUserRoleMapping(@RequestBody UserRoleMapping c){
       
//         try{
//             UserRoleMapping rr=ser.createUserRoleMapping(c);
//             return ResponseEntity.status(201).body(rr);
//         }
//         catch(Exception e){
//             return ResponseEntity.status(400).build();
//         }
//     }


//     @GetMapping
//     public ResponseEntity<List<UserRoleMapping>>getAllUserRoleMapping(){
//         try{
//             List<UserRoleMapping> cat=ser.getAllUserRoleMapping();
//             return ResponseEntity.status(HttpStatus.OK).body(cat);
//         }catch(RuntimeException e){
//             return ResponseEntity.status(200).build();
//         }
//     }
//     @GetMapping("/{id}")
//     public ResponseEntity<UserRoleMapping>getUserRoleMappingById(@PathVariable Long id){
//         UserRoleMapping rrr=ser.getUserRoleMappingById(id);
//         if(rrr==null)
//         {
//             return ResponseEntity.status(204).build();
//         }
//         return ResponseEntity.status(200).body(rrr);
//     }
//      @PutMapping("/{id}")
//      public ResponseEntity<UserRoleMapping>updateUserRoleMapping(@PathVariable Long id, @RequestBody UserRoleMapping r){
//         try{
//             UserRoleMapping ate=ser.updateUserRoleMapping(id,r);
//             return ResponseEntity.status(200).body(ate);
//         }
//         catch(RuntimeException e)
//         {
//             return ResponseEntity.status(204).build();
//         }catch(Exception e){
//             return ResponseEntity.status(204).build();
//         }
//     }


// }


// package com.examly.springapp.controller;

// import java.util.List;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import com.examly.springapp.model.UserRoleMapping;
// import com.examly.springapp.service.UserRoleMappingService;

// @RestController
// @RequestMapping("/api/userRoleMappings")
// public class UserRoleMappingController {

//     private final UserRoleMappingService userRoleMappingService;

//     public UserRoleMappingController(UserRoleMappingService userRoleMappingService) {
//         this.userRoleMappingService = userRoleMappingService;
//     }

//     @PostMapping
//     public ResponseEntity<UserRoleMapping> createUserRoleMapping(
//             @RequestBody UserRoleMapping mapping) {

//         try {
//             UserRoleMapping saved =userRoleMappingService.createUserRoleMapping(mapping);
//             return ResponseEntity.status(HttpStatus.CREATED).body(saved);
//         } catch (Exception e) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//     }

//     // Get All Role Mappings
//     @GetMapping
//     public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappings() {
//         try {
//             return ResponseEntity.status(HttpStatus.OK).body(userRoleMappingService.getAllUserRoleMappings());
//         } catch (Exception e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//         }
//     }

    

//     //  Get Mapping by ID
//     @GetMapping("/{id}")
//     public ResponseEntity<UserRoleMapping> getUserRoleMappingById(
//             @PathVariable Long id) {

//         try {
//             return ResponseEntity.status(HttpStatus.OK).body(userRoleMappingService.getUserRoleMappingById(id));
//         } catch (RuntimeException e) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//     }

//     // Update Mapping
//     @PutMapping("/{id}")
//     public ResponseEntity<UserRoleMapping> updateUserRoleMapping( @PathVariable Long id, @RequestBody UserRoleMapping mapping) {

//         try {
//             UserRoleMapping updated =userRoleMappingService.updateUserRoleMapping(id, mapping);
//             return ResponseEntity.status(HttpStatus.OK).body(updated);
//         } catch (RuntimeException e) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         } catch (Exception e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//         }
//     }

//     // Delete Mapping
//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {

//         try {
//             userRoleMappingService.deleteUserRoleMapping(id);
//             return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//         } catch (RuntimeException e) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//     }

//     // Get Roles by User ID
//     @GetMapping("/user/{userId}")
//     public ResponseEntity<List<UserRoleMapping>> getByUserRoleMappingId(@PathVariable Long userId) {

//         try {
//             List<UserRoleMapping> list = userRoleMappingService.getByUserRoleMappingId(userId);

//             if (list.isEmpty()) {
//                 return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//             }
//             return ResponseEntity.status(HttpStatus.OK).body(list);

//         } catch (Exception e) {
//             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//         }
//     }

    
//     // Get Mapping by User ID & Role ID
//     @GetMapping("/user/{userId}/role/{roleId}")
//     public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
//             @PathVariable Long userId,
//             @PathVariable Long roleId) {

//         try {
//             return ResponseEntity
//                     .status(HttpStatus.OK)
//                     .body(userRoleMappingService
//                             .getByUserIdAndRoleId(userId, roleId));
//         } catch (RuntimeException e) {
//             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//         }
//     }



  
// }

package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private final UserRoleMappingService userRoleMappingService;

    public UserRoleMappingController(UserRoleMappingService userRoleMappingService) {
        this.userRoleMappingService = userRoleMappingService;
    }

    @PostMapping
    public ResponseEntity<UserRoleMapping> createUserRoleMapping(
            @RequestBody UserRoleMapping mapping) {

        try {
            UserRoleMapping saved =userRoleMappingService.createUserRoleMapping(mapping);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllUserRoleMappings() {
        try {
            return ResponseEntity.status(200).body(userRoleMappingService.getAllUserRoleMappings());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getUserRoleMappingById( @PathVariable Long id) {

        try {
            return ResponseEntity.status(HttpStatus.OK).body(userRoleMappingService.getUserRoleMappingById(id));

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateUserRoleMapping(
            @PathVariable Long id,
            @RequestBody UserRoleMapping mapping) {

        try {
            UserRoleMapping updated = userRoleMappingService.updateUserRoleMapping(id, mapping);
            return ResponseEntity.status(HttpStatus.OK).body(updated);

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).build();

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {

        try {
            userRoleMappingService.deleteUserRoleMapping(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(
            @PathVariable Long userId) {

        try {
            List<UserRoleMapping> list = userRoleMappingService.getUserRoleMappingsByUserId(userId);

            if (list.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
            return ResponseEntity.status(HttpStatus.OK).body(list);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(@PathVariable Long userId,@PathVariable Long roleId) {

        try {
            return ResponseEntity.status(HttpStatus.OK).body(userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId, roleId));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
    }
}








