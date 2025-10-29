package com.app.skill_cloud.repository;

import com.app.skill_cloud.model.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<SkillCategory,Long> {

     Optional<SkillCategory> findByCategoryName(String categoryName);
}
