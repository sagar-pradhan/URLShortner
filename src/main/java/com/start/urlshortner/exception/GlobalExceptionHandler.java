package com.start.urlshortner.exception;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.start.urlshortner.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse> handleRunTimeException(RuntimeException ex) {
        ApiResponse apiResponse = new ApiResponse("Error", ex.getMessage(), null);
        return ResponseEntity.status(Response.SC_BAD_REQUEST).body(apiResponse);
    }
}
