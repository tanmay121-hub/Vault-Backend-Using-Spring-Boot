package com.learn.vault.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>> handleRuntimeEx (RuntimeException ex){

        Map<String,String> response = new HashMap<>();
        response.put("error","Operation Failed");
        response.put("message", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationExceptions(MethodArgumentNotValidException ex){

        Map<String ,String> response = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error)->{

            String fieldnames = ((FieldError) error).getField();
            String errormessages = error.getDefaultMessage();

            response.put(fieldnames,errormessages);
        });

        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
}
