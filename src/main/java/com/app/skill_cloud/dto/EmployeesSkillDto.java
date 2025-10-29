package com.app.skill_cloud.dto;

import com.app.skill_cloud.model.Tool;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeesSkillDto {

    private Long toolId;
    private String proficiencyLevel;
    private LocalDate updatedDate;


}
