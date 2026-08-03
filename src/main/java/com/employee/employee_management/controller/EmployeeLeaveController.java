
        package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.entity.Leave;
import com.employee.employee_management.entity.User;
import com.employee.employee_management.repository.EmployeeRepository;
import com.employee.employee_management.repository.LeaveRepository;
import com.employee.employee_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/my-leaves")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeLeaveController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @GetMapping("/{username}")
    public List<Leave> getMyLeaves(@PathVariable String username) {

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null || user.getEmployeeId() == null) {
            return List.of();
        }

        Employee employee = employeeRepository
                .findById(user.getEmployeeId())
                .orElse(null);

        if (employee == null) {
            return List.of();
        }

        return leaveRepository.findByEmployeeName(employee.getFirstName());
    }
}

