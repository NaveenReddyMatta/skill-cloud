package com.app.skill_cloud.service;

import com.app.skill_cloud.dto.LoginRequest;
import com.app.skill_cloud.dto.LoginResponse;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.repository.EmployeeRepository;
 import   com.app.skill_cloud.utility.JwtUtil;
import com.app.skill_cloud.utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class LoginService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    EmailService emailService;
    @Autowired
    JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest loginRequest) {
        Optional<Employee> empOpt = employeeRepository.findById(loginRequest.getEmployeeId());
        Employee employee=employeeRepository.findById(loginRequest.getEmployeeId()).get();
        if(empOpt.isPresent()) {
            Employee emp = empOpt.get();
            // Assume Employee has a getPassword() method and passwords are stored securely (hashed)
            if(passwordEncoder.matches(loginRequest.getPassword(), emp.getPassword())) {
                String role=emp.getRole();
                String employeeId=emp.getEmployeeId();
                String token=jwtUtil.generateToken(emp.getEmployeeId(),emp.getRole());
               // LoginResponse respone =
                // Password matched, generate JWT token
                return new LoginResponse(token,role,employeeId,employee.isPasswordResetRequired());
            } else {
                return null; // password mismatch
            }
        } else {
            return null; // employee not found
        }
    }

    public String forgetPassword(String email) throws EmployeeNotFoundException {
        if (email != null) {

            Employee employeeDetails=employeeRepository.findByEmail(email);
            if(employeeDetails == null){
                throw new EmployeeNotFoundException("employee nat found");
            }
            // Generate temporary password
            String tempPassword = generateTemporaryPassword();

            // Set temporary password (encoded)
            employeeDetails.setPassword(passwordEncoder.encode(tempPassword));
            employeeDetails.setPasswordResetRequired(true);

            // Save employee
            Employee savedEmployee = employeeRepository.save(employeeDetails);

            // Send email with temporary password
            try {
                emailService.sendTemporaryPasswordEmail(
                        savedEmployee.getEmail(),
                        savedEmployee.getName(),
                        savedEmployee.getEmployeeId(),
                        tempPassword
                );
            } catch (Exception e) {
                // Log the error but don't fail the operation
                System.err.println("Failed to send email: " + e.getMessage());
            }
            return "Employee with ID " + savedEmployee.getEmployeeId() + " saved successfully. Temporary password sent to email.";
        } else {
            return "Employee data is incorrect or incomplete";
        }
    }

    private String generateTemporaryPassword() {
        // Generate a random 10-character password
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        return sb.toString();
    }


}
