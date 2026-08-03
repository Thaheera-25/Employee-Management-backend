package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Department;
import com.employee.employee_management.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin("*")
public class DepartmentController {

    @Autowired
    private DepartmentRepository repository;

    @GetMapping
    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    @PostMapping
    public Department saveDepartment(@RequestBody Department department) {
        return repository.save(department);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        repository.deleteById(id);
    }
}