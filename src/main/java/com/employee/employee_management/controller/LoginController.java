
        package com.employee.employee_management.controller;

import com.employee.employee_management.entity.User;
import com.employee.employee_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> loginData) {

        String username = loginData.get("username");
        String password = loginData.get("password");

        Optional<User> user =
                userRepository.findByUsernameAndPassword(username, password);

        if (user.isPresent()) {
            return user.get().getRole();   // Returns ADMIN or EMPLOYEE
        }

        return "Invalid Username or Password";
    }
}


