package com.example.cqrs.common.response;

import com.example.cqrs.common.error.ErrorCodeIfs;
import com.example.cqrs.common.error.ErrorDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponse<T> {

    private Boolean success;
    private ErrorDto<T> error;

    public ErrorResponse<Void> of(ErrorCodeIfs errorCode) {
        return ErrorResponse.<Void>builder()
                .success(false)
                .error(ErrorDto.<Void>builder()
                        .code(errorCode.getCode())
                        .message(errorCode.getMessage())
                        .build())
                .build();
    }

    public ErrorResponse<Void> of(ErrorCodeIfs errorCode, String message) {
        return ErrorResponse.<Void>builder()
                .success(false)
                .error(ErrorDto.<Void>builder()
                        .code(errorCode.getCode())
                        .message(message)
                        .build())
                .build();
    }

    public ErrorResponse<T> of(T details, ErrorCodeIfs errorCode) {
        return ErrorResponse.<T>builder()
                .success(false)
                .error(ErrorDto.<T>builder()
                        .code(errorCode.getCode())
                        .message(errorCode.getMessage())
                        .details(details)
                        .build())
                .build();
    }

    public ErrorResponse<T> of(T details, ErrorCodeIfs errorCode, String message) {
        return ErrorResponse.<T>builder()
                .success(false)
                .error(ErrorDto.<T>builder()
                        .code(errorCode.getCode())
                        .message(message)
                        .details(details)
                        .build())
                .build();
    }
}
