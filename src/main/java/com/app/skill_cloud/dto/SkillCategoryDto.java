package com.app.skill_cloud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkillCategoryDto {
    private Long categoryId;
    private String categoryName;
}
