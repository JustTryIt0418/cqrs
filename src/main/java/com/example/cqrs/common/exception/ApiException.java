package com.example.cqrs.common.exception;

import com.example.cqrs.common.error.ErrorCodeIfs;
import lombok.Getter;

@Getter
public class ApiException extends RuntimeException {

    private final ErrorCodeIfs errorCode;
    private final transient Object details;

    public ApiException(ErrorCodeIfs errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.details = null;
    }

    public ApiException(ErrorCodeIfs errorCode, Object details) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.details = details;
    }

    public ApiException(ErrorCodeIfs errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.details = null;
    }

    public ApiException(ErrorCodeIfs errorCode, String message, Object details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details;
    }

    public ApiException(ErrorCodeIfs errorCode, Throwable t) {
        super(errorCode.getMessage(), t);
        this.errorCode = errorCode;
        this.details = null;
    }

    public ApiException(ErrorCodeIfs errorCode, Throwable t, Object details) {
        super(errorCode.getMessage(), t);
        this.errorCode = errorCode;
        this.details = details;
    }

    public ApiException(ErrorCodeIfs errorCode, String message, Throwable t) {
        super(message, t);
        this.errorCode = errorCode;
        this.details = null;
    }

    public ApiException(ErrorCodeIfs errorCode, String message, Throwable t, Object details) {
        super(message, t);
        this.errorCode = errorCode;
        this.details = details;
    }
}
