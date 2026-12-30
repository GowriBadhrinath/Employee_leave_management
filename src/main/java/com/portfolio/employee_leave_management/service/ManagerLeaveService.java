
package com.portfolio.employee_leave_management.service;

import com.portfolio.employee_leave_management.dto.LeaveRequestResponse;
import com.portfolio.employee_leave_management.entity.LeaveRequest;
import com.portfolio.employee_leave_management.repository.LeaveRequestRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerLeaveService {

    private final LeaveRequestRepository leaveRequestRepository;

    public ManagerLeaveService(
            LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    // View all pending leave requests
    public List<LeaveRequestResponse> getPendingLeaveRequests() {

        return leaveRequestRepository.findByStatus("PENDING")
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Approve a leave request
    public LeaveRequestResponse approveLeave(Long leaveId) {

        LeaveRequest leaveRequest = leaveRequestRepository
                .findById(leaveId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Leave request not found"));

        if (!"PENDING".equals(leaveRequest.getStatus())) {
            throw new IllegalStateException(
                    "Only pending leave requests can be approved");
        }

        leaveRequest.setStatus("APPROVED");

        LeaveRequest savedRequest =
                leaveRequestRepository.save(leaveRequest);

        return convertToResponse(savedRequest);
    }

    // Reject a leave request
    public LeaveRequestResponse rejectLeave(Long leaveId) {

        LeaveRequest leaveRequest = leaveRequestRepository
                .findById(leaveId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Leave request not found"));

        if (!"PENDING".equals(leaveRequest.getStatus())) {
            throw new IllegalStateException(
                    "Only pending leave requests can be rejected");
        }

        leaveRequest.setStatus("REJECTED");

        LeaveRequest savedRequest =
                leaveRequestRepository.save(leaveRequest);

        return convertToResponse(savedRequest);
    }

    // Convert Entity into DTO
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
