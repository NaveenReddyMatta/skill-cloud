package com.app.skill_cloud.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SingleEmployeeSkillsDto1 {
    private String employeeId;
    private String toolName;
    private String proficiencyLevel;
    private LocalDate updatedDate;
}
