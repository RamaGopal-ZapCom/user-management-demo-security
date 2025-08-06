package com.example.usermanagement.model.response;

/**
 * Created by Rama Gopal
 * Project Name - user-management-demo
 */


public class ErrorResponse {
    private String message;

    public ErrorResponse() {
    }

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }
}
