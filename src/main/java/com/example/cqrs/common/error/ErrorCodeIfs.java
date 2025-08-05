package com.example.cqrs.common.error;

public interface ErrorCodeIfs {
    Integer getStatusCode();
    String getCode();
    String getMessage();
}
