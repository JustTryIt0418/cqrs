package com.example.cqrs.domain.product.controller.model;

import com.example.cqrs.domain.product.enums.Currency;
import com.example.cqrs.domain.product.enums.ProductStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCreateRequest {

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
    private ProductDetail detail;
    @Valid
    @NotNull
    private ProductPrice price;
    @Valid
    @NotEmpty
    private List<ProductCategory> categories;
    @Valid
    @NotEmpty
    private List<ProductOptionGroup> optionGroups;
    @Valid
    @NotEmpty
    private List<ProductImage> images;
    @NotEmpty
    private List<Long> tags;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductDetail {

        @NotNull
        private BigDecimal weight;
        @NotNull
        private Map<String, Object> dimensions;
        @NotBlank
        private String materials;
        @NotBlank
        private String countryOfOrigin;
        @NotBlank
        private String warrantyInfo;
        @NotBlank
        private String careInstructions;
        @NotNull
        private Map<String, Object> additionalInfo;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductPrice {

        @NotNull
        private BigDecimal basePrice;
        @NotNull
        private BigDecimal salePrice;
        @NotNull
        private BigDecimal costPrice;
        @NotNull
        private Currency currency;
        @NotNull
        private BigDecimal taxRate;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductCategory {

        @NotNull
        private Long categoryId;
        @NotNull
        private Boolean isPrimary;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductOptionGroup {

        @NotBlank
        private String name;
        @NotNull
        private Integer displayOrder;
        @Valid
        private List<ProductOption> options;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductOption {

        @NotBlank
        private String name;
        @NotNull
        private BigDecimal additionalPrice;
        @NotBlank
        private String sku;
        @NotNull
        private Integer stock;
        @NotNull
        private Integer displayOrder;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductImage {

        @NotBlank
        private String url;
        @NotBlank
        private String altText;
        @NotNull
        private Boolean isPrimary;
        @NotNull
        private Integer displayOrder;

        private Long optionId;
    }
}
