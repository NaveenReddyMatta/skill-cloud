package com.app.skill_cloud.exception;

import com.app.skill_cloud.repository.ToolRepository;

public class ToolNotFoundException extends Exception {

    public ToolNotFoundException(String message){
        super(message);
    }
}
