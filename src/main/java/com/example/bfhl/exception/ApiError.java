package com.example.bfhl.exception;

public class ApiError {
    private boolean is_success = false;
    private String message;

    public ApiError(String message) { this.message = message; }
    public boolean isIs_success() { return is_success; }
    public String getMessage() { return message; }
}