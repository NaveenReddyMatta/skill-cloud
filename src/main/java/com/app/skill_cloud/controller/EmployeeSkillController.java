package com.app.skill_cloud.controller;

import com.app.skill_cloud.dto.*;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.exception.SkillNotFoundException;
import com.app.skill_cloud.exception.ToolNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.model.EmployeeSkill;
import com.app.skill_cloud.service.EmployeeSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skills")
public class EmployeeSkillController {
    @Autowired
   EmployeeSkillService employeeSkillService;

    @PostMapping("/addSkillLevel")
    public String saveEmployeeSkills(@RequestBody BulkEmployeeSkillDto bulkEmployeeSkillDto ) throws EmployeeNotFoundException, ToolNotFoundException {

        return employeeSkillService.saveEmployeeSkills(bulkEmployeeSkillDto);
    }

    @GetMapping("/findById/{employeeId}")
    public List<SingleEmployeeSkillsDto1> findSkillsByEmployeeId(@PathVariable String employeeId){

        return employeeSkillService.getDataByEmployeeId(employeeId);
    }

    @PutMapping("/updateEmployeeProficiencyLevel")
        public String updateEmployeeproficiencyLevelOfTool(@RequestBody SingleEmployeeSkillsDto singleEmployeeSkillsDto) throws SkillNotFoundException {
        return employeeSkillService.UpdateEmployeeSkillsByEmployeeIdAndToolId(singleEmployeeSkillsDto);
    }

    @GetMapping("/byToolAndLevel/{toolId}/{level}")
    public ResponseEntity<List<EmployeeSkillDtoForId>> getEmployeesByToolAndLevel(
            @PathVariable("toolId") Long toolId,
            @PathVariable("level") String level) {

        List<EmployeeSkillDtoForId> response = employeeSkillService.employeeSkillDtoForId(toolId, level.toUpperCase());
        return ResponseEntity.ok(response);
    }
}
