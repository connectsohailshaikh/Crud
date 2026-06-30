package com.staff_management_system.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class UsernameNotFoundException extends RuntimeException{

    private String message;

    public UsernameNotFoundException(){
        super();
    }

    public UsernameNotFoundException(String message) {
        super(message);
        this.message = message;
    }

}
