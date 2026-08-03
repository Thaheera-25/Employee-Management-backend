package com.employee.employee_management.service;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    public List<Employee> searchDepartment(String department) {
        return employeeRepository.findByDepartmentContainingIgnoreCase(department);
    }
    public Employee updateEmployee(Long id, Employee employeeDetails) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setSalary(employeeDetails.getSalary());

        return employeeRepository.save(employee);
    }
    public List<Employee> searchEmployees(String name) {
        return employeeRepository.findByFirstNameContainingIgnoreCase(name);
    }
    public Employee updateEmployeeImage(Long id, String imageName) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        employee.setImageName(imageName);

        return employeeRepository.save(employee);

    }

}