package com.example.cqrs.domain.product.controller.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductImageRequest {

    @NotBlank
    private String url;
    @NotBlank
    private String altText;
    @NotNull
    private Boolean isPrimary;
    @NotNull
    private Integer displayOrder;
    @NotNull
    private Long optionId;
}
