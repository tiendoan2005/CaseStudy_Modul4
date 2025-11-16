package com.example.userauth.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex, Model model) {
        String message = ex.getMessage() != null ? ex.getMessage() : "Something went wrong!";
        model.addAttribute("errorMessage", message);
        return "error"; // templates/error.html
    }
}
