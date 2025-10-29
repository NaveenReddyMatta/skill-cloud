package com.app.skill_cloud.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SingleEmployeeDto {

    private String employeeId;
    private String name;
    private String email;
   // private String password;
    private String summary;
  //  private String role;
    private LocalDate dateOfJoining;
}
