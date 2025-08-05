package com.example.cqrs.domain.review.service;

import com.example.cqrs.domain.review.controller.model.ProductReviewsRequest;
import com.example.cqrs.domain.review.controller.model.ProductReviewsResponse;
import com.example.cqrs.domain.review.controller.model.ReviewRequest;
import com.example.cqrs.domain.review.controller.model.ReviewDto;

public interface ReviewService {
    ProductReviewsResponse getProductReviews(Long productId, ProductReviewsRequest request);

    ReviewDto.Review createReview(Long productId, Long userId, ReviewRequest request);

    ReviewDto.ReviewSummary updateReview(Long reviewId, Long userId, ReviewRequest request);

    Void deleteReview(Long reviewId, Long userId);
}
