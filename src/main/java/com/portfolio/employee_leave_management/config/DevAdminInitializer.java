//dont commit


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
public class DevAdminInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DevAdminInitializer(
            EmployeeRepository employeeRepository,
            PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        String email = "admin@gmail.com";

        if (employeeRepository.existsByEmail(email)) {
            System.out.println("Admin account already exists.");
            return;
        }

        Employee admin = new Employee(
                "Admin",
                email,
                passwordEncoder.encode("Admin@123"),
                Role.ADMIN
        );

        employeeRepository.save(admin);

        System.out.println("Development admin account created.");
    }
}
