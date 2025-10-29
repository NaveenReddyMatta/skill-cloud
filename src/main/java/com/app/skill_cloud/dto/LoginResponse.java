package com.app.skill_cloud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {

   private String token;
   private String role;
   private String employeeId;
   private boolean passwordResetRequired;
//    public LoginResponse(String token, String role) {
//    }
}
