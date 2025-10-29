package com.app.skill_cloud.service;

import com.app.skill_cloud.dto.SkillCategoryDto;
import com.app.skill_cloud.exception.CategoryNotFoundException;
import com.app.skill_cloud.model.SkillCategory;
import com.app.skill_cloud.repository.CategoryRepository;
import com.app.skill_cloud.repository.ToolRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    ToolRepository toolRepository;

    // This method contains the implementation to add the category
    public String addCategory (SkillCategory category) throws CategoryNotFoundException {
        if (category != null){
            Optional<SkillCategory> check=categoryRepository.findByCategoryName(category.getCategoryName().toUpperCase());
           if(check.isPresent()){
               return "Category already Exists";
           }
            category.setCategoryName(category.getCategoryName().toUpperCase());
            categoryRepository.save(category);
            return "Category registered successfully";
        }
        return "Failed to add category";
    }

    //This method contains the implementation delete the category by using the category name,
    //And it also deletes the tools linked with that category
    @Transactional
    public String deleteCategory(String categoryName) throws CategoryNotFoundException {
        if (categoryName != null) {
            SkillCategory skillCategory=categoryRepository.findByCategoryName(categoryName).orElseThrow(() -> new CategoryNotFoundException("category not found"));
            toolRepository.deleteAll(skillCategory.getTools());
            categoryRepository.delete(skillCategory);
            return "Category and the tools behind the category removed successfully ";
        }
         return null;
    }
//Below method contains the implementation to update name of category
    public String updateCategoryByName(String oldCategory, String categoryName) throws CategoryNotFoundException {

        String oldcategoryName=oldCategory.toUpperCase();
        SkillCategory category=categoryRepository.findByCategoryName(oldcategoryName).orElseThrow(() -> new CategoryNotFoundException("category not found"));
        category.setCategoryName(categoryName.toUpperCase());
        categoryRepository.save(category);
        return "Category updated successfully";
    }

    //Below method contains the implementation to get the list of categorys
    public List<SkillCategoryDto> categorysList(){
        List<SkillCategory> categoryList=categoryRepository.findAll();
         List<SkillCategoryDto> listOfCategory= categoryList.stream().map(this::covertToSkillCategoryDto).collect(Collectors.toList());
        return  listOfCategory;
    }

  public  SkillCategoryDto covertToSkillCategoryDto (SkillCategory skillCategory){
     return new SkillCategoryDto(skillCategory.getCategoryId(), skillCategory.getCategoryName());
    }
}