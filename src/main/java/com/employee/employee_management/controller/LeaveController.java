package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Leave;
import com.employee.employee_management.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "http://localhost:3000")
public class LeaveController {

    @Autowired
    private LeaveRepository leaveRepository;

    // Get all leave requests
    @GetMapping
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Apply Leave
    @PostMapping
    public Leave applyLeave(@RequestBody Leave leave) {

        // Every new request starts as Pending
        leave.setStatus("Pending");

        return leaveRepository.save(leave);
    }

    // Approve Leave
    @PutMapping("/approve/{id}")
    public Leave approveLeave(@PathVariable Long id) {

        Optional<Leave> leave = leaveRepository.findById(id);

        if (leave.isPresent()) {

            Leave leaveRequest = leave.get();

            leaveRequest.setStatus("Approved");

            return leaveRepository.save(leaveRequest);
        }

        return null;
    }

    // Reject Leave
    @PutMapping("/reject/{id}")
    public Leave rejectLeave(@PathVariable Long id) {

        Optional<Leave> leave = leaveRepository.findById(id);

        if (leave.isPresent()) {

            Leave leaveRequest = leave.get();

            leaveRequest.setStatus("Rejected");

            return leaveRepository.save(leaveRequest);
        }

        return null;
    }

    // Delete Leave
    @DeleteMapping("/{id}")
    public void deleteLeave(@PathVariable Long id) {
        leaveRepository.deleteById(id);
    }

}