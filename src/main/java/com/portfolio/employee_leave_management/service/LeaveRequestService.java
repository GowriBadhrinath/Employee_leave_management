
package com.portfolio.employee_leave_management.service;

import com.portfolio.employee_leave_management.dto.LeaveRequestRequest;
import com.portfolio.employee_leave_management.dto.LeaveRequestResponse;
import com.portfolio.employee_leave_management.entity.Employee;
import com.portfolio.employee_leave_management.entity.LeaveRequest;
import com.portfolio.employee_leave_management.repository.EmployeeRepository;
import com.portfolio.employee_leave_management.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveRequestService(
            LeaveRequestRepository leaveRequestRepository,
            EmployeeRepository employeeRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
    }

    public LeaveRequestResponse applyForLeave(
            String employeeEmail,
            LeaveRequestRequest request) {

        Employee employee = employeeRepository.findByEmail(employeeEmail)
                .orElseThrow(() ->
                        new IllegalArgumentException("Employee not found"));

        LeaveRequest leaveRequest = new LeaveRequest();

        leaveRequest.setStartDate(request.getStartDate());
        leaveRequest.setEndDate(request.getEndDate());
        leaveRequest.setReason(request.getReason());

        // Employee is assigned by the backend.
        leaveRequest.setEmployee(employee);

        // Every new leave request starts as PENDING.
        leaveRequest.setStatus("PENDING");

        LeaveRequest savedRequest =
                leaveRequestRepository.save(leaveRequest);

        return convertToResponse(savedRequest);
    }

    public List<LeaveRequestResponse> getEmployeeLeaveHistory(
            String employeeEmail) {

        Employee employee = employeeRepository.findByEmail(employeeEmail)
                .orElseThrow(() ->
                        new IllegalArgumentException("Employee not found"));

        return leaveRequestRepository.findByEmployeeId(employee.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private LeaveRequestResponse convertToResponse(
            LeaveRequest leaveRequest) {

        return new LeaveRequestResponse(
                leaveRequest.getId(),
                leaveRequest.getStartDate(),
                leaveRequest.getEndDate(),
                leaveRequest.getReason(),
                leaveRequest.getStatus(),
                leaveRequest.getEmployee().getId(),
                leaveRequest.getEmployee().getEmail()
        );
    }
}
