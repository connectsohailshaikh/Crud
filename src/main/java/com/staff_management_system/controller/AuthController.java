package com.staff_management_system.controller;

import com.staff_management_system.dto.JwtRequest;
import com.staff_management_system.dto.JwtResponse;
import com.staff_management_system.entity.Employee;
import com.staff_management_system.entity.User;
import com.staff_management_system.repository.UserRepository;
import com.staff_management_system.security.JwtService;
import com.staff_management_system.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
//@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private EmployeeService employeeService;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public AuthController(AuthenticationManager authenticationManager, UserDetailsService userDetailsService,
                          JwtService jwtService, EmployeeService employeeService, UserRepository userRepository,
                          PasswordEncoder passwordEncoder){
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.employeeService = employeeService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {

        // 1. Verify username and password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 2. Load user from DB
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

        // 3. Generate token
        String token = jwtService.generateToken(userDetails);

        // 4. Return token + username
        return ResponseEntity.ok(new JwtResponse(token, userDetails.getUsername()));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody JwtRequest request) {

        // Step 1 — reuse your EXISTING service method
        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());

        employeeService.saveEmployee(employee); // ← same method you already have

        // Step 2 — now create the login account
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_USER");
        user.setEmployee(employee);
        userRepository.save(user);

        return ResponseEntity.ok("Registered");
    }


}