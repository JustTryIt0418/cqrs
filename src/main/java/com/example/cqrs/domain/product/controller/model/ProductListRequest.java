package com.example.cqrs.domain.product.controller.model;

import com.example.cqrs.domain.product.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductListRequest {
    private Integer page = 1;
    private Integer perPage = 10;
    private String sort = "created_at:desc";
    private ProductStatus status;
    private Integer minPrice;
    private Integer maxPrice;
    private List<Long> category;
    private Long seller;
    private Long brand;
    private List<Long> tag;
    private Boolean inStock;
    private String search;
    private LocalDate createdFrom;
    private LocalDate createdTo;
}
