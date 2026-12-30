
package com.portfolio.employee_leave_management.config;

import com.portfolio.employee_leave_management.service.CustomUserDetailsService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.AuthenticationEntryPoint;

import com.portfolio.employee_leave_management.config.JwtAuthenticationFilter;

import java.io.IOException;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            CustomUserDetailsService userDetailsService) {

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
    }

    // Password encryption
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Authentication provider
    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider authProvider =
                new DaoAuthenticationProvider(userDetailsService);

        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    // Authentication manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    // Handle access denied errors (403)
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {

        return (request, response, exception) -> {

            response.setStatus(HttpStatus.FORBIDDEN.value());

            response.setContentType(
                    MediaType.APPLICATION_JSON_VALUE);

            response.getWriter().write(
                    "{\"error\":\"You do not have permission to access this resource\"}"
            );
        };
    }

// Handle unauthenticated requests (401)
@Bean
public AuthenticationEntryPoint authenticationEntryPoint() {

    return (request, response, exception) -> {

        response.setStatus(HttpStatus.UNAUTHORIZED.value());

        response.setContentType(
                MediaType.APPLICATION_JSON_VALUE);

        response.getWriter().write(
                "{\"error\":\"Authentication required. Please provide a valid JWT token.\"}"
        );
    };
}

    // Main Spring Security configuration
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            // Disable CSRF for stateless JWT API
            .csrf(csrf -> csrf.disable())

            // Do not create HTTP sessions
            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS))

            // Set authentication provider
            .authenticationProvider(authenticationProvider())

            // Role-based authorization
            .authorizeHttpRequests(auth -> auth

                // Public registration and login
                .requestMatchers("/api/auth/**").permitAll()

                // Employee APIs
                .requestMatchers("/api/leaves/**")
                    .hasRole("EMPLOYEE")

                // Manager APIs
                .requestMatchers("/api/manager/**")
                    .hasRole("MANAGER")

                // Admin APIs
                .requestMatchers("/api/admin/**")
                    .hasRole("ADMIN")

                // All other endpoints require authentication
                .anyRequest().authenticated()
            )

            // Handle access denied errors
            .exceptionHandling(exception -> exception
    .accessDeniedHandler(accessDeniedHandler())
    .authenticationEntryPoint(authenticationEntryPoint())
)

            // Add JWT filter before username/password filter
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
