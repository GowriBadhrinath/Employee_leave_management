// Dont commit this


package com.portfolio.employee_leave_management.config;

import com.portfolio.employee_leave_management.entity.Employee;
import com.portfolio.employee_leave_management.enums.Role;
import com.portfolio.employee_leave_management.repository.EmployeeRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("!prod")
public class DevManagerInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DevManagerInitializer(
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {

        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        String email = "manager@gmail.com";

        if (employeeRepository.existsByEmail(email)) {
            System.out.println("Manager account already exists.");
            return;
        }

        Employee manager = new Employee(
                "David",
                email,
                passwordEncoder.encode("Manager@123"),
                Role.MANAGER
        );

        employeeRepository.save(manager);

        System.out.println("Development manager account created.");
    }
}
