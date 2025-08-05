package com.example.cqrs.domain.review.service.mapper;

import com.example.cqrs.domain.main.db.entity.UserEntity;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.review.controller.model.ReviewRequest;
import com.example.cqrs.domain.review.controller.model.ReviewDto;
import com.example.cqrs.domain.review.db.entity.ReviewEntity;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewDto.Review toReview(ReviewEntity review) {
        return ReviewDto.Review.builder()
                .id(review.getId())
                .user(toUser(review.getUser()))
                .rating(review.getRating())
                .title(review.getTitle())
                .content(review.getContent())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .verifiedPurchase(review.getVerifiedPurchase())
                .helpfulVotes(review.getHelpfulVotes())
                .build();
    }

    public ReviewDto.User toUser(UserEntity user) {
        return ReviewDto.User.builder()
                .id(user.getId())
                .name(user.getName())
                .avatarUrl(user.getAvatarUrl())
                .build();
    }

    public ReviewEntity toReviewEntity(ProductEntity product, UserEntity user, ReviewRequest request) {
        return ReviewEntity.builder()
                .product(product)
                .user(user)
                .title(request.getTitle())
                .content(request.getContent())
                .rating(request.getRating())
                .build();
    }

    public ReviewDto.ReviewSummary toReviewSummary(ReviewEntity review) {
        return ReviewDto.ReviewSummary.builder()
                .id(review.getId())
                .rating(review.getRating())
                .title(review.getTitle())
                .content(review.getContent())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}
