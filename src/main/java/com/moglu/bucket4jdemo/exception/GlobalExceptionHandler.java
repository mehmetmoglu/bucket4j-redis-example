package com.moglu.bucket4jdemo.exception;

import com.moglu.bucket4jdemo.model.exception.RateLimitedException;
import com.moglu.bucket4jdemo.model.exception.ResourceNotFoundException;
import com.moglu.bucket4jdemo.model.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RateLimitedException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public ErrorResponse handleRateLimitedException(RateLimitedException exception) {
        return new ErrorResponse("rate.limited", exception.getMessage());
    }

    @ExceptionHandler(ResponseStatusException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public ErrorResponse handleResponseStatusException(ResponseStatusException exception) {
        return new ErrorResponse(exception.getStatusCode().toString(), exception.getReason());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public ErrorResponse handleResourceNotFoundException(ResourceNotFoundException exception) {
        return new ErrorResponse(exception.getMessage(), exception.getMessage());
    }
}
