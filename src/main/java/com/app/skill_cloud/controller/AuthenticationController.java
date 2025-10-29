package com.app.skill_cloud.controller;

import com.app.skill_cloud.dto.LoginRequest;
import com.app.skill_cloud.dto.LoginResponse;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse token = loginService.login(loginRequest);

        if(token != null) {
            // return token in response
            return ResponseEntity.status(200).body(token);
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @PostMapping("/forgetPassword")
    public String forgetPassword(@RequestParam String email) throws EmployeeNotFoundException {

        return loginService.forgetPassword(email);
    }
}
