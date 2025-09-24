package com.cts.pms.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class ApiGlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiException handlerForMethodArgumentNotValidException(MethodArgumentNotValidException e,
                                                                  HttpServletRequest request){
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        StringBuilder sb = new StringBuilder();
        for(FieldError fieldError: fieldErrors){
            sb.append(fieldError.getField() + ": " + fieldError.getDefaultMessage() + " ");
        }
        ApiException apiException = ApiException.builder().
                timestramp(LocalDateTime.now()).
                path(request.getRequestURI()).
                error("Invalid Input").
                status(400).
                message(sb.toString()).build();
        return apiException;
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiException handlerRuntimeException(RuntimeException e, HttpServletRequest request){
        ApiException apiException = ApiException.builder().
                timestramp(LocalDateTime.now()).
                message(e.getMessage()).
                error("Bad Request").
                status(400).
                path(request.getRequestURI()).
                build();
        return apiException;
    }
}