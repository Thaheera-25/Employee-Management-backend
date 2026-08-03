package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Payroll;
import com.employee.employee_management.repository.PayrollRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin(origins = "http://localhost:3000")
public class PayrollController {

    @Autowired
    private PayrollRepository payrollRepository;

    @GetMapping
    public List<Payroll> getAllPayroll() {
        return payrollRepository.findAll();
    }

    @PostMapping
    public Payroll savePayroll(@RequestBody Payroll payroll) {

        Double basicSalary = payroll.getBasicSalary() == null ? 0.0 : payroll.getBasicSalary();
        Double bonus = payroll.getBonus() == null ? 0.0 : payroll.getBonus();
        Double deductions = payroll.getDeductions() == null ? 0.0 : payroll.getDeductions();

        payroll.setNetSalary(basicSalary + bonus - deductions);

        return payrollRepository.save(payroll);
    }

    @DeleteMapping("/{id}")
    public void deletePayroll(@PathVariable Long id) {
        payrollRepository.deleteById(id);
    }
}