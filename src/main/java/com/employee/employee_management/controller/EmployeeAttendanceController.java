
        package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Attendance;
import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.entity.User;
import com.employee.employee_management.repository.AttendanceRepository;
import com.employee.employee_management.repository.EmployeeRepository;
import com.employee.employee_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/my-attendance")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeAttendanceController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @GetMapping("/{username}")
    public List<Attendance> getAttendance(@PathVariable String username) {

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

        return attendanceRepository.findByEmployeeName(employee.getFirstName());
    }
}

