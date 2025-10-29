package com.app.skill_cloud.service;

import com.app.skill_cloud.dto.*;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.exception.SkillNotFoundException;
import com.app.skill_cloud.exception.ToolNotFoundException;
import com.app.skill_cloud.model.Employee;
import com.app.skill_cloud.model.EmployeeSkill;
import com.app.skill_cloud.model.Tool;
import com.app.skill_cloud.repository.EmployeeRepository;
import com.app.skill_cloud.repository.EmployeeSkillRepository;
import com.app.skill_cloud.repository.ToolRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeSkillService {
    @Autowired
    EmployeeSkillRepository employeeSkillRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    ToolRepository toolRepository;
    @Transactional
    public String saveEmployeeSkills(BulkEmployeeSkillDto request) throws EmployeeNotFoundException, ToolNotFoundException {
        // 1. Validate employee
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new EmployeeNotFoundException(request.getEmployeeId()+" Employee is not found"));
        //2.validate the tools
        List<Long> missingToolIds = request.getSkillDtos().stream()
                .map(EmployeesSkillDto::getToolId)
                .filter(toolId -> !toolRepository.existsById(toolId))
                .collect(Collectors.toList());

        if (!missingToolIds.isEmpty()) {
            throw new ToolNotFoundException(
                    "Tools not found with IDs: " + missingToolIds);
        }
               // 3. Save all skills
        request.getSkillDtos().forEach(skillDto -> {
            Optional<EmployeeSkill> existingSkillOpt = employeeSkillRepository
                    .findByEmployeeIdAndToolId(employee.getEmployeeId(), skillDto.getToolId());

            if (existingSkillOpt.isPresent()) {
                EmployeeSkill existingSkill = existingSkillOpt.get();
                existingSkill.setProficiencyLevel(skillDto.getProficiencyLevel().toUpperCase());
                existingSkill.setUpdatedDate(LocalDate.now());
                employeeSkillRepository.save(existingSkill);
            } else {
                EmployeeSkill newSkill = new EmployeeSkill();
                newSkill.setEmployee(employee);
                newSkill.setTool(toolRepository.findById(skillDto.getToolId()).get()); // safer to fetch
                newSkill.setProficiencyLevel(skillDto.getProficiencyLevel().toUpperCase());
                newSkill.setUpdatedDate(LocalDate.now());
                employeeSkillRepository.save(newSkill);
            }

//            EmployeeSkill skill = new EmployeeSkill();
//            skill.setEmployee(employee);
//            skill.setTool(new Tool(skillDto.getToolId()));
//            skill.setProficiencyLevel(skillDto.getProficiencyLevel());
//            skill.setUpdatedDate(LocalDate.now());
//            EmployeeSkill availableSkill=employeeSkillRepository.findByEmployeeIdAndToolId(skill.getEmployee().getEmployeeId(),skill.getTool().getToolid()).get();
//        if(availableSkill == null){
//          employeeSkillRepository.save(skill);
//        }else {
//            availableSkill.setProficiencyLevel(skillDto.getProficiencyLevel());
//            availableSkill.setUpdatedDate(LocalDate.now());
//            employeeSkillRepository.save(availableSkill);
//        }

        });

        // 3. Return a success message
        return request.getSkillDtos().size() + "Skills added successfully for employee ID: " + request.getEmployeeId();
    }

    public List<SingleEmployeeSkillsDto1> getDataByEmployeeId(String employeeId){

        List<EmployeeSkill> employeeSkill=employeeSkillRepository.findByEmployeeId(employeeId);

        return employeeSkill.stream().map(this::convertToSingleEmployeeSkillsDto).collect(Collectors.toList());

}


     public SingleEmployeeSkillsDto1 convertToSingleEmployeeSkillsDto(EmployeeSkill employeeSkill){
        return new SingleEmployeeSkillsDto1
                (employeeSkill.getEmployee().getEmployeeId(),employeeSkill.getTool().getToolName(),employeeSkill.getProficiencyLevel(),employeeSkill.getUpdatedDate());
}

      //Below method comntains the implementation to update the Skill proficiency level of the employee
       public String UpdateEmployeeSkillsByEmployeeIdAndToolId(SingleEmployeeSkillsDto singleEmployeeSkillsDto) throws SkillNotFoundException {
        EmployeeSkill employeeSkillsDto=employeeSkillRepository.findByEmployeeIdAndToolId(singleEmployeeSkillsDto.getEmployeeId(),singleEmployeeSkillsDto.getToolId())
                .orElseThrow(()-> new SkillNotFoundException("Employee with tool was not matched"));
        employeeSkillsDto.setProficiencyLevel(singleEmployeeSkillsDto.getProficiencyLevel());
        employeeSkillsDto.setUpdatedDate(LocalDate.now());
        employeeSkillRepository.save(employeeSkillsDto);
        return employeeSkillsDto.getTool().getToolName() +" is updated to "+singleEmployeeSkillsDto.getProficiencyLevel() ;
       }

//       public void getAllEmployeesSkills(){
//
//        List<EmployeeSkill> allemployeessData=employeeSkillRepository.findAll();
//
//        Map<String,List<EmployeeSkill>> orginlemployeeresponse=allemployeessData.stream()
//                                            .collect(Collectors.groupingBy(employeeSkill ->
//                                             employeeSkill.getEmployee().getEmployeeId()));
//           List<EmployeesSkillDto> skillList=orginlemployeeresponse.values()
//                   .stream()
//                   .map(this::covertToEmployeeSkillDto)
//                   .collect(Collectors.toList());
//         Map<String ,List<EmployeesSkillDto>> response=new HashMap<>();
//        Map<String ,List<EmployeesSkillDto>> convert=orginlemployeeresponse.
//                values().stream().map(this::covertToEmployeeSkillDto).collect(Collectors.toList());//  }

       public List<EmployeesSkillDto> covertToEmployeeSkillDto(List<EmployeeSkill> employeeSkills) {

        List<EmployeesSkillDto> reponse=employeeSkills.stream().map(es ->{
           EmployeesSkillDto dto=new EmployeesSkillDto();
           dto.setToolId(es.getTool().getToolid());
           dto.setProficiencyLevel(es.getProficiencyLevel());
           dto.setUpdatedDate(es.getUpdatedDate());
           return dto;
        }).collect(Collectors.toList());
        return reponse;
       }

       public  EmployeeSkillDtoForId employeeSkillDtoForId(EmployeeSkill employeeSkill){
        return new EmployeeSkillDtoForId(employeeSkill.getEmployee().getEmployeeId());
       }

       public List<EmployeeSkillDtoForId> employeeSkillDtoForId(Long id , String level){
        List<EmployeeSkill> emp=employeeSkillRepository.findByTool_ToolidAndProficiencyLevel(id,level);
      List<EmployeeSkillDtoForId> respone=emp.stream().map(this::employeeSkillDtoForId).collect(Collectors.toUnmodifiableList());
      return respone;
       }
}