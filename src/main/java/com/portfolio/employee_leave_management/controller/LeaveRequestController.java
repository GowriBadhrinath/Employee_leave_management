
package com.portfolio.employee_leave_management.controller;

import com.portfolio.employee_leave_management.dto.LeaveRequestRequest;
import com.portfolio.employee_leave_management.dto.LeaveRequestResponse;
import com.portfolio.employee_leave_management.service.LeaveRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @PostMapping("/apply")
    @ResponseStatus(HttpStatus.CREATED)
    public LeaveRequestResponse applyForLeave(
            @Valid @RequestBody LeaveRequestRequest request,
            Authentication authentication) {

        String employeeEmail = authentication.getName();

        return leaveRequestService.applyForLeave(
                employeeEmail,
                request
        );
    }

    @GetMapping("/my")
    public List<LeaveRequestResponse> getMyLeaveHistory(
            Authentication authentication) {

        String employeeEmail = authentication.getName();

        return leaveRequestService.getEmployeeLeaveHistory(employeeEmail);
    }
}
