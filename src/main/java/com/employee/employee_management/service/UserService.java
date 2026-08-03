package com.employee.employee_management.service;

import com.employee.employee_management.entity.User;
import com.employee.employee_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String register(User user) {

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        userRepository.save(user);
        return "Registration Successful";
    }
    public String updatePassword(String username, String password) {

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null) {
            return "Username not found";
        }

        user.setPassword(password);

        userRepository.save(user);

        return "Password Updated Successfully";
    }

}