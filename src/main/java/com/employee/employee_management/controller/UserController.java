package com.employee.employee_management.controller;

import com.employee.employee_management.entity.User;
import com.employee.employee_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }
    @PutMapping("/reset-password")
    public String resetPassword(@RequestBody User user) {

        return userService.updatePassword(
                user.getUsername(),
                user.getPassword()
        );

    }

}