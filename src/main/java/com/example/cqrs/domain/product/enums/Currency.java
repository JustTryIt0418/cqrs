package com.example.cqrs.domain.product.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Currency {

    KRW("대한민국 원"),
    ;

    private final String description;
}
