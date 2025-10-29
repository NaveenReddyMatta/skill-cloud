package com.app.skill_cloud.repository;

import com.app.skill_cloud.model.EmployeeSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill,Long> {

 // void deleteByEmployee(String employee);

 @Modifying
 @Query("DELETE FROM EmployeeSkill es WHERE es.employee.employeeId = :employeeId")
 void deleteByEmployeeId(@Param("employeeId") String employeeId);

 @Query("SELECT es FROM EmployeeSkill es WHERE es.employee.employeeId = :employeeId")
 List<EmployeeSkill> findByEmployeeId(@Param("employeeId") String employeeId);

 @Query("SELECT es FROM EmployeeSkill es WHERE es.employee.employeeId = :employeeId AND es.tool.id = :toolId")
 Optional<EmployeeSkill> findByEmployeeIdAndToolId(@Param("employeeId") String employeeId,
                                                   @Param("toolId") Long toolId);

List<EmployeeSkill> findByTool_ToolidAndProficiencyLevel(Long id,String name);
}
