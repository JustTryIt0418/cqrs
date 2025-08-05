package com.example.cqrs.domain.review.controller;

import com.example.cqrs.common.response.ApiResponse;
import com.example.cqrs.domain.review.controller.model.ProductReviewsRequest;
import com.example.cqrs.domain.review.controller.model.ProductReviewsResponse;
import com.example.cqrs.domain.review.controller.model.ReviewDto;
import com.example.cqrs.domain.review.controller.model.ReviewRequest;
import com.example.cqrs.domain.review.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/products/{id}/reviews")
    public ApiResponse<ProductReviewsResponse> getProductReviews(
            @PathVariable("id") Long productId,
            @ParameterObject ProductReviewsRequest request
    ) {
        return ApiResponse.ok(
                reviewService.getProductReviews(productId, request),
                "상품 리뷰를 성공적으로 조회했습니다."
        );
    }

    @PostMapping("/products/{id}/reviews")
    public ResponseEntity<ApiResponse<ReviewDto.Review>> createReview(
            @PathVariable("id") Long productId,
            @RequestBody ReviewRequest request
    ) {
        Long userId = 1L; // 임시

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(
                        reviewService.createReview(productId, userId, request),
                        "리뷰가 성공적으로 등록되었습니다."
        ));
    }

    @PutMapping("/reviews/{id}")
    public ApiResponse<ReviewDto.ReviewSummary> updateReview(
            @PathVariable("id") Long reviewId,
            @RequestBody ReviewRequest request
    ) {
        Long userId = 1L; // 임시

        return ApiResponse.ok(
                reviewService.updateReview(reviewId, userId, request),
                "리뷰가 성공적으로 수정되었습니다."
        );
    }

    @DeleteMapping("/reviews/{id}")
    public ApiResponse<Void> deleteReview(
            @PathVariable("id") Long reviewId
    ) {
        Long userId = 1L; // 임시

        return ApiResponse.ok(
                reviewService.deleteReview(reviewId, userId),
                "리뷰가 성공적으로 삭제되었습니다."
        );
    }
}
