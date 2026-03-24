package com.lkns.care.rh.exception.handler;



import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.lkns.care.rh.exception.*;
import com.lkns.care.rh.shared.ErrorMessage;


@RestControllerAdvice
public class AppExceptionHandler {

    @ExceptionHandler(value = {EntityNotFoundException.class})
    public ResponseEntity<ErrorMessage> entityNotFoundException(EntityNotFoundException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.NOT_FOUND, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = {EntityAlreadyExistsException.class})
    public ResponseEntity<ErrorMessage> entityAlreadyExistsException(EntityAlreadyExistsException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.CONFLICT, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = {BadRequestException.class})
    public ResponseEntity<ErrorMessage> badRequestException(BadRequestException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.BAD_REQUEST, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {UnauthorizedException.class})
    public ResponseEntity<ErrorMessage> unauthorizedException(UnauthorizedException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.UNAUTHORIZED, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(value = {AccessDeniedException.class})
    public ResponseEntity<ErrorMessage> accessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.FORBIDDEN, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    public ResponseEntity<ErrorMessage> methodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ErrorMessage errorMessage = ErrorMessage.builder()
                .message("Validation error")
                .details(ex.getBindingResult().getFieldErrors().toString())
                .timestamp(new Date())
                .code(HttpStatus.BAD_REQUEST.value())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {InternalServerError.class})
    public ResponseEntity<ErrorMessage> internalServerError(InternalServerError ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.INTERNAL_SERVER_ERROR, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = {Exception.class})
    public ResponseEntity<ErrorMessage> handleAllExceptions(Exception ex, HttpServletRequest request) {
        ErrorMessage errorMessage = buildErrorMessage(ex, HttpStatus.INTERNAL_SERVER_ERROR, request);
        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ErrorMessage buildErrorMessage(Exception ex, HttpStatus status, HttpServletRequest request) {
        return ErrorMessage.builder()
                .message(ex.getMessage())
                .timestamp(new Date())
                .code(status.value())
                .path(request.getRequestURI())
                .build();
    }
}