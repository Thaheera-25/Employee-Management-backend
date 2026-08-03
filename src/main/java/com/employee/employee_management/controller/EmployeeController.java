package com.employee.employee_management.controller;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee Deleted Successfully";
    }

    @GetMapping("/search")
    public List<Employee> searchEmployee(@RequestParam String name) {
        return employeeService.searchEmployees(name);
    }

    @GetMapping("/department")
    public List<Employee> searchDepartment(@RequestParam String department) {
        return employeeService.searchDepartment(department);
    }

    @PostMapping("/{id}/upload-image")
    public Employee uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        try {

            // Folder where images will be stored
            String uploadDir = "uploads/";

            // Create uploads folder if it doesn't exist
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Get original filename
            String fileName = file.getOriginalFilename();

            // Save file to uploads folder
            Files.copy(
                    file.getInputStream(),
                    uploadPath.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );

            // Save filename in database
            return employeeService.updateEmployeeImage(id, fileName);

        }  catch (Exception e) {

        e.printStackTrace();   // Prints the real error in console

        throw new RuntimeException("Image upload failed: " + e.getMessage());

    }
    }

}