package com.app.skill_cloud.controller;

import com.app.skill_cloud.dto.EmployeeResponseDto;
import com.app.skill_cloud.dto.SingleEmployeeDto;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeesController {
    @Autowired
    EmployeeService employeeService;

    //This is the controller to register the employee
    @PostMapping("/addEmployee")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employee) {
        String result = employeeService.saveEmployee(employee);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(result);

    }

    @GetMapping("/getemployeeByid/{id}")
    public SingleEmployeeDto getEmployrById(@PathVariable String id){
        return employeeService.getEmployeeById(id);

    }

    @GetMapping("/employeesList")
    public List<EmployeeResponseDto> getEmployeesWithIdAndName(){
        return employeeService.getAllEmployeesIdAndNames();
    }

    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployeeByEmployeeId(@PathVariable String employeeId) throws EmployeeNotFoundException {
        String id=employeeId.toUpperCase();
        String result = employeeService.deleteEmployeeById(id);
        return result;
    }

    @PutMapping("/updateDetails")
    public String updateEmployeeDetails(@RequestBody Employee employee){
        String result =employeeService.updateEmployeeDetails(employee);
        return result;
    }

    @GetMapping("/getall/employees")
    public List<SingleEmployeeDto> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @PostMapping("/change/password")
    public ResponseEntity<String> changePassword(
            @RequestParam String employeeId,
            @RequestParam String currentPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword) throws EmployeeNotFoundException {

        String result = employeeService.changePassword(
                employeeId.toUpperCase(),
                currentPassword,
                newPassword,
                confirmPassword
        );
        return ResponseEntity.ok(result);
    }
}