package com.example.sweetshop.exception;

import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ApiError handle(RuntimeException ex) {
        return new ApiError(ex.getMessage());
    }
}