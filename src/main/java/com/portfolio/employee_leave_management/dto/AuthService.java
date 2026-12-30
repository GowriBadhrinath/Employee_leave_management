package com.portfolio.employee_leave_management.dto;

import com.portfolio.employee_leave_management.dto.AuthResponse;
import com.portfolio.employee_leave_management.dto.LoginRequest;
import com.portfolio.employee_leave_management.dto.RegisterRequest;
import com.portfolio.employee_leave_management.entity.Employee;
import com.portfolio.employee_leave_management.enums.Role;
import com.portfolio.employee_leave_management.repository.EmployeeRepository;
import com.portfolio.employee_leave_management.service.CustomUserDetailsService;
import com.portfolio.employee_leave_management.service.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthService(
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            CustomUserDetailsService userDetailsService,
            JwtService jwtService) {

        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    // Employee Registration
    public AuthResponse register(RegisterRequest request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "An employee with this email already exists");
        }

        Employee employee = new Employee(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                Role.EMPLOYEE
        );

        employeeRepository.save(employee);

        return new AuthResponse(
                "Registration successful. Please log in.",
                null,
                employee.getEmail(),
                employee.getRole().name()
        );
    }

    // Employee Login
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getEmail());

        String token = jwtService.generateToken(userDetails);

        Employee employee = employeeRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new IllegalArgumentException("Employee not found"));

        return new AuthResponse(
                "Login successful",
                token,
                employee.getEmail(),
                employee.getRole().name()
        );
    }
}
