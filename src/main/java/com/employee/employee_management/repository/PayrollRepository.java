
        package com.employee.employee_management.repository;

import com.employee.employee_management.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmployeeName(String employeeName);

}

