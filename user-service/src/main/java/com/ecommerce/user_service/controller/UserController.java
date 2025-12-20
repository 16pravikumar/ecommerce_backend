package com.ecommerce.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

@Autowired
//private UserService userService;

    @GetMapping("/users")// Admin access only
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<String> usersList(){
        return ResponseEntity.status(HttpStatus.OK).body("Users Details Successfully");
    }

    @GetMapping("/user")
    public  String userActiveList(){
        return "All active users";
    }

    @DeleteMapping("/delete/{id}")// Admin access only
    @PreAuthorize("hasRole('admin')")
    public  String userDelete(@PathVariable Long id){
        return "Selected Users Deleted";
    }

   /* @PutMapping("/update/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        User updatedUser = userService.updateUser(id, userDto);
        UserDto responseDto = convertToDto(updatedUser);
        return ResponseEntity.ok(responseDto);
    }

    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setRoll(user.getRole());
        dto.setStatus(user.getStatus());
        return dto;
    }*/


    @PutMapping("/status")// Admin access only
    public  String userRoleUpdate(){
        return "Selected Users role updated";
    }
}


@PutMapping("/active_user")// Admin access only
public  String userRoleUpdate(){
    return "Active Role Users  updated1";
}
}
