package com.example.B_HospitalManagementSystem.exceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

public class PatientNotFoundException  extends  RuntimeException{

    public PatientNotFoundException(String msg){
        super(msg);
    }
}
