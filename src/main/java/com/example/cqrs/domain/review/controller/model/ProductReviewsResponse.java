package com.example.cqrs.domain.review.controller.model;

import com.example.cqrs.common.dto.PaginationDto;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductReviewsResponse {

    private List<ReviewDto.Review> items;
    private ProductDto.RatingSummary summary;
    private PaginationDto.PaginationInfo pagination;
}
