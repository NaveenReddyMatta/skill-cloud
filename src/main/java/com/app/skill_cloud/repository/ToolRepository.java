package com.app.skill_cloud.repository;

import com.app.skill_cloud.model.Tool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ToolRepository extends JpaRepository<Tool,Long> {

//    @Query("SELECT t FROM Tool t WHERE t.toolName = :toolName")
//    Optional<Tool> findByToolName(@Param("toolName") String toolName);
//
//    // Change from existsByName to existsByToolName
//    boolean existsByToolName(String toolName);

    // Exact uppercase match
    @Query("SELECT t FROM Tool t WHERE t.toolName = UPPER(:toolName)")
    Optional<Tool> findByToolName(@Param("toolName") String toolName);

    // Uppercase existence check
    @Query("SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END " +
            "FROM Tool t WHERE t.toolName = UPPER(:toolName)")
    boolean existsByToolName(@Param("toolName") String toolName);

    @Query("SELECT t FROM Tool t WHERE t.skillCategory.categoryId = :categoryId")
    List<Tool> findByCategoryId(@Param("categoryId") Long categoryId);
}
