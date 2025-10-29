package com.app.skill_cloud.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeResponseDto {

    private String employeeId;
    private String name;

    public EmployeeResponseDto(@NotBlank(message = "Employee ID is required") String employeeId, @NotBlank(message = "Name is required") String name) {
                      this.employeeId=employeeId;
                      this.name=name;
    }
}
