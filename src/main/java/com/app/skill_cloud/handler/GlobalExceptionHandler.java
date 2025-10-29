package com.app.skill_cloud.handler;

import com.app.skill_cloud.dto.ErrorResponse;
import com.app.skill_cloud.exception.CategoryNotFoundException;
import com.app.skill_cloud.exception.EmployeeNotFoundException;
import com.app.skill_cloud.exception.SkillNotFoundException;
import com.app.skill_cloud.exception.ToolNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//This class is for to maintain the Exception in global level
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFound(CategoryNotFoundException ex){
        ErrorResponse error =new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Resource Not Found", ex.getMessage());

        return new  ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFound(EmployeeNotFoundException ex){
        ErrorResponse error =new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Resource Not Found", ex.getMessage());

        return new  ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ToolNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFound(ToolNotFoundException ex){
        ErrorResponse error =new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Resource Not Found", ex.getMessage());

        return new  ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SkillNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCategoryNotFound(SkillNotFoundException ex){
        ErrorResponse error =new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Resource Not Found", ex.getMessage());

        return new  ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

}
