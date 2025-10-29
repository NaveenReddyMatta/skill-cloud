package com.app.skill_cloud.repository;

import com.app.skill_cloud.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

   // @Query("DELETE FROM EmployeeSkill es WHERE es.employee.employeeId = :employeeId")
    void deleteByEmployeeId(String employeeId);

    Employee findByEmail(String email);
}
