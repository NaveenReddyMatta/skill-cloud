package com.app.skill_cloud.service;

import com.app.skill_cloud.dto.EmployeeResponseDto;
import com.app.skill_cloud.dto.SingleEmployeeDto;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.model.EmployeeSkill;
import com.app.skill_cloud.repository.EmployeeRepository;
import com.app.skill_cloud.repository.EmployeeSkillRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    EmployeeSkillRepository employeeSkillRepository;

    //It saves the record of the new employee
//    public String saveEmployes(Employee employee) {
//        if (employee != null) {
//
//            if (employee.getEmployeeId() != null) {
//                employee.setEmployeeId(employee.getEmployeeId().toUpperCase());
//                employee.setName(employee.getName().toUpperCase());
//                Employee savedEmployee = employeeRepository.save(employee);
//                return "Employee with ID " + savedEmployee.getEmployeeId() + " saved successfully";
//            }
//
//        } else {
//            return "EmployeeId is Incorrect";
//        }
//        return "Employee registration failed";
//    }

    public String saveEmployee(Employee employee) {
        if (employee != null && employee.getEmployeeId() != null) {
            // Convert to uppercase
            employee.setEmployeeId(employee.getEmployeeId().toUpperCase());
            employee.setName(employee.getName().toUpperCase());

            // Generate temporary password
            String tempPassword = generateTemporaryPassword();

            // Set temporary password (encoded)
            employee.setPassword(passwordEncoder.encode(tempPassword));
            employee.setPasswordResetRequired(true);

            // Save employee
            Employee savedEmployee = employeeRepository.save(employee);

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


    public String changePassword(String employeeId, String currentPassword, String newPassword, String confirmPassword) throws EmployeeNotFoundException {
        // Find employee
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        // Validate inputs
        if (!newPassword.equals(confirmPassword)) {
            return "New password and confirmation password do not match";
        }

        // Verify current password
        if (!passwordEncoder.matches(currentPassword, employee.getPassword())) {
            return "Current password is incorrect";
        }

        // Check if new password is different from current
        if (passwordEncoder.matches(newPassword, employee.getPassword())) {
            return "New password must be different from current password";
        }

        // Validate password strength
        if (newPassword.length() < 8) {
            return "Password must be at least 8 characters long";
        }

        // Update password
        employee.setPassword(passwordEncoder.encode(newPassword));
        employee.setPasswordResetRequired(false); // Reset the flag

        employeeRepository.save(employee);

        return "Password changed successfully";
    }

    //In the below method it contains the implementation to retrieve the list lo all EmployeeId's and EmployeesNames
    public List<EmployeeResponseDto> getAllEmployeesIdAndNames() {

        List<Employee> employeeList = employeeRepository.findAll();

        return employeeList.stream()
                .map(employee ->
                        new EmployeeResponseDto(employee.getEmployeeId(), employee.getName()))
                .collect(Collectors.toList());
    }

    //This method contains the implementation to find the employee by their emloyeeId
    public ResponseEntity<Employee> findEmployeeById(String employeeId) throws EmployeeNotFoundException {

        if (employeeId != null) {
            Employee employeeDetails = employeeRepository.findById(employeeId)
                    .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
            return ResponseEntity.ok().body(employeeDetails);
        }

        return null;
    }

    //This method contains the implementation to delete the employee and also it deete the skill set of employee
    @Transactional
    public String deleteEmployeeById(String employeeId) throws EmployeeNotFoundException {
        if (employeeId != null) {

            System.out.println(employeeId);
            Employee employeeDetails = employeeRepository.findById(employeeId).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
            //It deletes the all skill levels that are associated with the employee

            employeeRepository.deleteByEmployeeId(employeeId);
            //Deletes the record of employee in the employee table
            // employeeRepository.delete(employeeDetails);
        } else {
            return "Please enter employeeId";
        }
        return "Employee deleted successfully ";
    }

    // Below method contains the implementation to update the details of the employees
    public String updateEmployeeDetails(Employee employee) {


        Optional<Employee> optionalEmployee = employeeRepository.findById(employee.getEmployeeId());

        if (optionalEmployee.isEmpty()) {
            return "Employee not found";
        }

        Employee existingEmployee = optionalEmployee.get();
        //existingEmployee.setEmployeeId(employee.getEmployeeId());
        existingEmployee.setName(employee.getName().toUpperCase());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPassword(employee.getPassword());
        existingEmployee.setDateOfJoining(employee.getDateOfJoining());
        existingEmployee.setSummary(employee.getSummary());

        employeeRepository.save(existingEmployee);
        return "Employee details updated successfully";
    }

    public SingleEmployeeDto getEmployeeById(String employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow();

        return new SingleEmployeeDto(employee.getEmployeeId(), employee.getName(), employee.getEmail(), employee.getSummary(), employee.getDateOfJoining());

    }

    //return all the employees
    public List<SingleEmployeeDto> getAllEmployees() {
        List<Employee> employee = employeeRepository.findAll();

        List<SingleEmployeeDto> emplist = employee.stream().map(this::convertToSingleEmployeeDto).collect(Collectors.toUnmodifiableList());

        return emplist;

    }

    public SingleEmployeeDto convertToSingleEmployeeDto(Employee emp) {
        SingleEmployeeDto dto = new SingleEmployeeDto();
        dto.setEmployeeId(emp.getEmployeeId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setSummary(emp.getSummary());
        dto.setDateOfJoining(emp.getDateOfJoining());
        return dto;
    }
}