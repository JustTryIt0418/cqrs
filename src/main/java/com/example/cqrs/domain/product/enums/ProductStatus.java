package com.example.cqrs.domain.product.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ProductStatus {

    ACTIVE("활성화"),
    DELETED("삭제"),
    OUT_OF_STOCK("재고 없음"),
    ;

    private final String description;
}
