
package com.portfolio.employee_leave_management.service;

import com.portfolio.employee_leave_management.dto.AdminEmployeeResponse;
import com.portfolio.employee_leave_management.entity.Employee;
import com.portfolio.employee_leave_management.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminEmployeeService {

    private final EmployeeRepository employeeRepository;

    public AdminEmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Convert Employee entity into safe response DTO
    private AdminEmployeeResponse convertToResponse(Employee employee) {

        return new AdminEmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getRole().name()
        );
    }

    // View all employees
    public List<AdminEmployeeResponse> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // View employee by ID
    public AdminEmployeeResponse getEmployeeById(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found with ID: " + employeeId));

        return convertToResponse(employee);
    }

    // Delete employee
    public void deleteEmployee(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found with ID: " + employeeId));

        employeeRepository.delete(employee);
    }
}
