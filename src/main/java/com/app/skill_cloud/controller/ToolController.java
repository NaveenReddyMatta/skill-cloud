package com.app.skill_cloud.controller;

import com.app.skill_cloud.dto.SkillCategoryDto;
import com.app.skill_cloud.dto.ToolDto;
import com.app.skill_cloud.exception.CategoryNotFoundException;
import com.app.skill_cloud.exception.DuplicateResourceException;
import com.app.skill_cloud.exception.ToolNotFoundException;
import com.app.skill_cloud.model.SkillCategory;
import com.app.skill_cloud.model.Tool;
import com.app.skill_cloud.service.ToolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tools")
public class ToolController {

    @Autowired
    ToolService toolService;
    @PostMapping("/add/tool")
    public String addtool(@RequestBody Tool tool) throws CategoryNotFoundException, DuplicateResourceException {

        String result=toolService.addTool(tool);
        return result;
    }

    @GetMapping("/get/toolsByCategory")
   public Map<SkillCategoryDto, List<ToolDto>> getToolsByCategory()
    {
        return toolService.getToolsByCategory();
   }

   @PutMapping("/updateTool")
   public ResponseEntity<String> updateToolName(
           @RequestParam String oldName,
           @RequestParam String newName) throws ToolNotFoundException, DuplicateResourceException {
       String result = toolService.updateToolName(oldName, newName);
       return ResponseEntity.ok(result);
   }

   @DeleteMapping("deleteTool/{id}")
   public String deleteTool(@PathVariable Long id) throws ToolNotFoundException {

        String result=toolService.deleteTool(id);

        return result;
   }

   @GetMapping("/getToolsbyCatogeryId/{id}")
    public List<ToolDto> getToolsByCatogery(@PathVariable Long id){
        return toolService.findToolByCatogeryId(id);
   }


   @GetMapping("/getTools")
    public List<ToolDto> getAllTools(){
        return toolService.getAllTools();
   }


}
