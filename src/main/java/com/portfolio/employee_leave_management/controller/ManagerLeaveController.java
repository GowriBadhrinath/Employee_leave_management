
package com.portfolio.employee_leave_management.controller;

import com.portfolio.employee_leave_management.dto.LeaveRequestResponse;
import com.portfolio.employee_leave_management.service.ManagerLeaveService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/leaves")
public class ManagerLeaveController {

    private final ManagerLeaveService managerLeaveService;

    public ManagerLeaveController(
            ManagerLeaveService managerLeaveService) {
        this.managerLeaveService = managerLeaveService;
    }

    // View all pending leave requests
    @GetMapping("/pending")
    public ResponseEntity<List<LeaveRequestResponse>>
            getPendingLeaveRequests() {

        List<LeaveRequestResponse> requests =
                managerLeaveService.getPendingLeaveRequests();

        return ResponseEntity.ok(requests);
    }

    // Approve leave request
    @PutMapping("/{leaveId}/approve")
    public ResponseEntity<LeaveRequestResponse> approveLeave(
            @PathVariable Long leaveId) {

        LeaveRequestResponse response =
                managerLeaveService.approveLeave(leaveId);

        return ResponseEntity.ok(response);
    }

    // Reject leave request
    @PutMapping("/{leaveId}/reject")
    public ResponseEntity<LeaveRequestResponse> rejectLeave(
            @PathVariable Long leaveId) {

        LeaveRequestResponse response =
                managerLeaveService.rejectLeave(leaveId);

        return ResponseEntity.ok(response);
    }
}
