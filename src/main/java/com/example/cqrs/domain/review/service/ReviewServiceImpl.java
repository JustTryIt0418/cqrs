package com.example.cqrs.domain.review.service;

import com.example.cqrs.common.dto.PaginationDto;
import com.example.cqrs.common.error.ErrorCode;
import com.example.cqrs.common.exception.ApiException;
import com.example.cqrs.domain.main.db.entity.UserEntity;
import com.example.cqrs.domain.main.db.repository.UserRepository;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.product.db.repository.ProductRepository;
import com.example.cqrs.domain.product.service.mapper.ProductMapper;
import com.example.cqrs.domain.review.controller.model.ProductReviewsRequest;
import com.example.cqrs.domain.review.controller.model.ProductReviewsResponse;
import com.example.cqrs.domain.review.controller.model.ReviewRequest;
import com.example.cqrs.domain.review.controller.model.ReviewDto;
import com.example.cqrs.domain.review.db.entity.ReviewEntity;
import com.example.cqrs.domain.review.db.repository.ReviewRepository;
import com.example.cqrs.domain.review.service.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ReviewMapper reviewMapper;
    private final ProductMapper productMapper;

    @Override
    public ProductReviewsResponse getProductReviews(Long productId, ProductReviewsRequest request) {
        Pageable pageable = PaginationDto.toPageable(request.getPage(), request.getPage(), request.getSort());
        Page<ReviewEntity> reviewPage = reviewRepository.findReviewsByProductId(productId, pageable);

        ProductDto.RatingSummary ratingSummary = productMapper.toRatingSummary(reviewPage.getContent());

        PaginationDto.PaginationInfo pagination = PaginationDto.PaginationInfo.builder()
                .totalItems(reviewPage.getTotalElements())
                .totalPages(reviewPage.getTotalPages())
                .currentPage(reviewPage.getNumber() + 1)
                .perPage(reviewPage.getSize())
                .build();

        return ProductReviewsResponse.builder()
                .items(reviewPage.getContent().stream()
                        .map(reviewMapper::toReview)
                        .collect(Collectors.toList()))
                .summary(ratingSummary)
                .pagination(pagination)
                .build();
    }

    @Override
    public ReviewDto.Review createReview(Long productId, Long userId, ReviewRequest request) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "product id : " + productId));

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "userId id : " + userId));

        ReviewEntity review = reviewMapper.toReviewEntity(product, user, request);
        review = reviewRepository.save(review);

        return reviewMapper.toReview(review);
    }

    @Override
    public ReviewDto.ReviewSummary updateReview(Long reviewId, Long userId, ReviewRequest request) {
        ReviewEntity review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "review id : " + reviewId));

        if (!Objects.equals(review.getUser().getId(), userId)) {
            throw new ApiException(ErrorCode.FORBIDDEN, "다른 사용자의 리뷰를 수정할 권한이 없습니다.");
        }

        review.setTitle(request.getTitle());
        review.setContent(request.getContent());
        review.setRating(request.getRating());

        review = reviewRepository.save(review);

        return reviewMapper.toReviewSummary(review);
    }

    @Override
    public Void deleteReview(Long reviewId, Long userId) {
        ReviewEntity review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "review id : " + reviewId));

        if (!Objects.equals(review.getUser().getId(), userId)) {
            throw new ApiException(ErrorCode.FORBIDDEN, "다른 사용자의 리뷰를 삭제할 권한이 없습니다.");
        }

        reviewRepository.deleteById(reviewId);
        return null;
    }
}
