package com.example.cqrs.common.exceptionhandler;

import com.example.cqrs.common.error.ErrorCode;
import com.example.cqrs.common.error.ErrorCodeIfs;
import com.example.cqrs.common.error.ErrorDto;
import com.example.cqrs.common.exception.ApiException;
import com.example.cqrs.common.response.ApiResponse;
import com.example.cqrs.common.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponse<Object>> handleApiException(ApiException ex) {
        log.error("", ex);

        ErrorResponse<Object> errorResponse = ErrorResponse.builder()
                .success(false)
                .error(ErrorDto.builder()
                        .code(ex.getErrorCode().getCode())
                        .message(ex.getErrorCode().getMessage())
                        .details(ex.getDetails())
                        .build())
                .build();

        return ResponseEntity.status(ex.getErrorCode().getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse<Object>> validationException(MethodArgumentNotValidException ex) {
        Map<String, String> details = ex.getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        it -> {
                            String rejectedValue = it.getRejectedValue() != null ? it.getRejectedValue().toString() : "null";
                            String message = it.getDefaultMessage() != null ? it.getDefaultMessage() : "Invalid value";
                            return message + " (value: " + rejectedValue + ")";
                        }
                ));

        ErrorResponse<Object> errorResponse = ErrorResponse.builder()
                .success(false)
                .error(ErrorDto.builder()
                        .code(ErrorCode.INVALID_INPUT.getCode())
                        .message(ErrorCode.INVALID_INPUT.getMessage())
                        .details(details)
                        .build())
                .build();

        return ResponseEntity
                .status(ErrorCode.INVALID_INPUT.getStatusCode())
                .body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse<Object>> handleException(Exception ex) {
        log.error("", ex);

        ErrorResponse<Object> errorResponse = ErrorResponse.builder()
                .success(false)
                .error(ErrorDto.builder()
                        .code(ErrorCode.INTERNAL_ERROR.getCode())
                        .message(ErrorCode.INTERNAL_ERROR.getMessage())
                        .build())
                .build();

        return ResponseEntity.status(ErrorCode.INTERNAL_ERROR.getStatusCode()).body(errorResponse);
    }
}
