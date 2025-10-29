package com.app.skill_cloud.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BulkEmployeeSkillDto {
    private String employeeId;
    private List<EmployeesSkillDto> skillDtos;
}