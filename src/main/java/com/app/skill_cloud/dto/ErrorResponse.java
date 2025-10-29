package com.app.skill_cloud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private int statusCode;
    private String error;
    private String message;

//    public ErrorResponse(int statusCode, String message) {
//        this.statusCode=statusCode;
//        this.message=message;
//    }
}
