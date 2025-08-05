package com.example.cqrs.domain.product.controller.model;

import com.example.cqrs.common.dto.PaginationDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductListResponse {

    private List<ProductDto.ProductSummary> items;
    private PaginationDto.PaginationInfo pagination;
}
