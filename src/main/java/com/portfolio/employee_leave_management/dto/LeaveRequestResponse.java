package com.portfolio.employee_leave_management.dto;

import java.time.LocalDate;

public class LeaveRequestResponse {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String status;
    private Long employeeId;
    private String employeeEmail;

    public LeaveRequestResponse() {
    }

    public LeaveRequestResponse(
            Long id,
            LocalDate startDate,
            LocalDate endDate,
            String reason,
            String status,
            Long employeeId,
            String employeeEmail) {

        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
        this.employeeId = employeeId;
        this.employeeEmail = employeeEmail;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }
}
