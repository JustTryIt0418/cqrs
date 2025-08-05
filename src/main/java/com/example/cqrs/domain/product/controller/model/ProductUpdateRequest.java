package com.example.cqrs.domain.product.controller.model;

import com.example.cqrs.domain.product.enums.ProductStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductUpdateRequest {

    @NotBlank
    private String name;
    @NotBlank
    private String slug;
    @NotBlank
    private String shortDescription;
    @NotBlank
    private String fullDescription;
    @NotNull
    private Long sellerId;
    @NotNull
    private Long brandId;
    @NotNull
    private ProductStatus status;
    @Valid
    @NotNull
    private ProductCreateRequest.ProductDetail detail;
    @Valid
    @NotNull
    private ProductCreateRequest.ProductPrice price;
    @Valid
    @NotEmpty
    private List<ProductCreateRequest.ProductCategory> categories;
    @Valid
    @NotEmpty
    private List<ProductCreateRequest.ProductOptionGroup> optionGroups;
    @Valid
    @NotEmpty
    private List<ProductCreateRequest.ProductImage> images;
    @NotEmpty
    private List<Long> tags;
}
