package com.example.usermanagement.exception;

/**
 * Created by Rama Gopal
 * Project Name - user-management-demo
 */
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
