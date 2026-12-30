
package com.portfolio.employee_leave_management.controller;

import com.portfolio.employee_leave_management.dto.AdminEmployeeResponse;
import com.portfolio.employee_leave_management.service.AdminEmployeeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/employees")
public class AdminEmployeeController {

    private final AdminEmployeeService adminEmployeeService;

    public AdminEmployeeController(
            AdminEmployeeService adminEmployeeService) {
        this.adminEmployeeService = adminEmployeeService;
    }

    // View all employees
    @GetMapping
    public ResponseEntity<List<AdminEmployeeResponse>> getAllEmployees() {

        return ResponseEntity.ok(
                adminEmployeeService.getAllEmployees());
    }

    // View employee by ID
    @GetMapping("/{employeeId}")
    public ResponseEntity<AdminEmployeeResponse> getEmployeeById(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                adminEmployeeService.getEmployeeById(employeeId));
    }

    // Delete employee
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long employeeId) {

        adminEmployeeService.deleteEmployee(employeeId);

        return ResponseEntity.ok(
                "Employee deleted successfully");
    }
}
