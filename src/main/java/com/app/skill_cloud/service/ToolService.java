package com.app.skill_cloud.service;

import com.app.skill_cloud.dto.SkillCategoryDto;
import com.app.skill_cloud.dto.ToolDto;
import com.app.skill_cloud.exception.CategoryNotFoundException;
import com.app.skill_cloud.exception.DuplicateResourceException;
import com.app.skill_cloud.exception.ToolNotFoundException;
import com.app.skill_cloud.model.SkillCategory;
import com.app.skill_cloud.model.Tool;
import com.app.skill_cloud.repository.CategoryRepository;
import com.app.skill_cloud.repository.ToolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ToolService {
    @Autowired
    ToolRepository toolRepository;
    @Autowired
    CategoryRepository  categoryRepository;
    //This method contains the implementation to add the tools under the category
    public String addTool(Tool tool) throws CategoryNotFoundException, DuplicateResourceException {

        SkillCategory category=categoryRepository.findById(tool.getSkillCategory().getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category does not exist"));
        tool.setSkillCategory(category);
        if (toolRepository.existsByToolName(tool.getToolName().toUpperCase())) {

            throw new DuplicateResourceException("Tool already exists with name: " + tool.getToolName());
        }
        tool.setToolName(tool.getToolName().toUpperCase());
        toolRepository.save(tool);
        return "Tool added successfully";

    }

//This service helps manage tools and group them by their categories.
//    Fetches all tools from the database.
//    Groups them by their category (like "Programming", "Design", etc.).
//    Returns a map where:
//    Key: The category (SkillCategory object
//    Value: List of tools (Tool objects) belonging to that category

    public Map<SkillCategoryDto, List<ToolDto>> getToolsByCategory(){
        List<Tool> allTools = toolRepository.findAll();

        Map<SkillCategory,List<Tool>> groupByEntry=allTools.stream()
                .collect(Collectors.groupingBy(Tool::getSkillCategory));

        Map<SkillCategoryDto,List<ToolDto>> result = new HashMap<>();

        groupByEntry.forEach((category,tools) ->{
            SkillCategoryDto categoryDto = covertToSkillCategoryDto(category);
            List<ToolDto> tool=tools.stream().map(this::convertToToolDto).collect(Collectors.toList());
            result.put(categoryDto,tool);
                }
        );
               return result;
    }
    public  SkillCategoryDto covertToSkillCategoryDto(SkillCategory skillCategory){
        return new SkillCategoryDto(skillCategory.getCategoryId(),skillCategory.getCategoryName());
    }
    public ToolDto convertToToolDto(Tool tool) {
        return new ToolDto(
                tool.getToolid(),
                tool.getToolName()
        );
    }

//This method contains the implementation to update the tool name

    public String updateToolName(String oldName ,String newName) throws ToolNotFoundException, DuplicateResourceException {
         String oldToolName=oldName.toUpperCase();
         String newToolName=newName.toUpperCase();
        Tool tool=toolRepository.findByToolName(oldToolName).orElseThrow(() -> new ToolNotFoundException("Tool not found :"+oldName));

        if (toolRepository.existsByToolName(newName)) {

            throw new DuplicateResourceException("Tool already exists with name: " + newName);
        }
        tool.setToolName(newToolName);
        toolRepository.save(tool);
        return "Tool name updated";
    }


    //Below method contains the implementation to delete the tool by id
    public String  deleteTool(Long toolId) throws ToolNotFoundException {

        toolRepository.findById(toolId).orElseThrow(()-> new ToolNotFoundException("Tool not found"));
        if(toolId != null){
            toolRepository.deleteById(toolId);
            return "tool deleted successfully";
        }
        return "Tool not found";
    }

    //return tools by catogery id
    public List<ToolDto> findToolByCatogeryId(Long categoryId){
       List<Tool> toolsbycatogery=toolRepository.findByCategoryId(categoryId);
       List<ToolDto> response= toolsbycatogery.stream().map(this::convertToToolDto).collect(Collectors.toUnmodifiableList());
       return response;
    }
    //Get all Tools
    public List<ToolDto> getAllTools(){
        List<Tool> allTools=toolRepository.findAll();
      List<ToolDto>  respose= allTools.stream()
                      .map(this::convertToToolDto)
                      .collect(Collectors.toUnmodifiableList());
        return respose;
    }


}
