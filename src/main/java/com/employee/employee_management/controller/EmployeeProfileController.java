
        package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.entity.User;
import com.employee.employee_management.repository.EmployeeRepository;
import com.employee.employee_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeProfileController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/{username}")
    public Employee getProfile(@PathVariable String username) {

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null || user.getEmployeeId() == null) {
            return null;
        }

        return employeeRepository.findById(user.getEmployeeId()).orElse(null);
    }
}

