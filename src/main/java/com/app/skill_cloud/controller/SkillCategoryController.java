package com.app.skill_cloud.controller;

import com.app.skill_cloud.dto.SkillCategoryDto;
import com.app.skill_cloud.exception.CategoryNotFoundException;
import com.app.skill_cloud.model.SkillCategory;
import com.app.skill_cloud.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class SkillCategoryController {

    @Autowired
    CategoryService  categoryService;

    @PostMapping("/addCategory")
    public String addCatrgory(@RequestBody SkillCategory skillCategory) throws CategoryNotFoundException {

        String result = categoryService.addCategory(skillCategory);

        return result;
    }

    @PutMapping("/updateCategory")
    public String updateCategoryByName(@RequestParam String oldCategory,
                                       @RequestParam String newCategoryName) throws CategoryNotFoundException {

        String result=categoryService.updateCategoryByName(oldCategory,newCategoryName);
        return result;
    }


    @DeleteMapping("/deleteCategory/{categoryName}")
    public String deleteCategoryByName(@PathVariable String categoryName) throws CategoryNotFoundException {
String name=categoryName.toUpperCase();
        String result=categoryService.deleteCategory(name);
        return result;
    }

    @GetMapping("/categoryList")
    public List<SkillCategoryDto> categorysList(){
        return categoryService.categorysList();
    }
}
