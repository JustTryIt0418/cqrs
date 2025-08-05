package com.example.cqrs.common.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode implements ErrorCodeIfs {

    INVALID_INPUT(400, "INVALID_INPUT", "잘못된 입력 데이터"),
    RESOURCE_NOT_FOUND(404, "RESOURCE_NOT_FOUND", "요청한 리소스를 찾을 수 없음"),
    UNAUTHORIZED(401, "UNAUTHORIZED", "인증되지 않은 요청"),
    FORBIDDEN(403, "FORBIDDEN", "권한이 없는 요청"),
    CONFLICT(409, "CONFLICT", "리소스 충돌 발생"),
    INTERNAL_ERROR(500, "INTERNAL_ERROR", "서버 내부 오류"),
    ;

    private final Integer statusCode;
    private final String code;
    private final String message;
}
