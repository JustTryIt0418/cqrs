package com.example.cqrs.domain.review.controller.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductReviewsRequest {

    private Integer page = 1;
    private Integer perPage = 10;
    private String sort = "created_at:desc";
    private Integer rating;
}
