package com.example.cqrs.domain.product.service.mapper;

import com.example.cqrs.domain.category.db.entity.CategoryEntity;
import com.example.cqrs.domain.main.db.entity.BrandEntity;
import com.example.cqrs.domain.main.db.entity.SellerEntity;
import com.example.cqrs.domain.main.db.entity.TagEntity;
import com.example.cqrs.domain.product.controller.model.ProductCreateRequest;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import com.example.cqrs.domain.product.db.entity.ProductDetailEntity;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.product.db.entity.ProductImageEntity;
import com.example.cqrs.domain.product.db.entity.ProductOptionEntity;
import com.example.cqrs.domain.product.db.entity.ProductOptionGroupEntity;
import com.example.cqrs.domain.product.db.entity.ProductPriceEntity;
import com.example.cqrs.domain.product.enums.ProductStatus;
import com.example.cqrs.domain.review.db.entity.ReviewEntity;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class ProductMapper {

    public ProductDto.ProductSummary toProductSummary(ProductEntity product) {
        return ProductDto.ProductSummary.builder()
                .id(product.getId())
                .name(product.getName())
                .slug(product.getSlug())
                .shortDescription(product.getShortDescription())
                .basePrice(product.getPrice().getBasePrice())
                .salePrice(product.getPrice().getSalePrice())
                .currency(product.getPrice().getCurrency())
                .primaryImage(product.getImages().stream()
                        .filter(ProductImageEntity::getIsPrimary)
                        .findFirst()
                        .map(this::toImage)
                        .orElse(null)
                )
                .brand(toBrand(product.getBrand()))
                .seller(toSeller(product.getSeller()))
                .rating(product.getReviews().stream()
                        .mapToInt(ReviewEntity::getRating)
                        .average()
                        .orElse(0.0)
                )
                .reviewCount(product.getReviews().size())
                .inStock(product.getStatus().equals(ProductStatus.ACTIVE))
                .status(product.getStatus())
                .createdAt(product.getCreatedAt())
                .build();
    }

    public ProductDto.Product toProduct(ProductEntity product) {
        return ProductDto.Product.builder()
                .id(product.getId())
                .name(product.getName())
                .slug(product.getSlug())
                .shortDescription(product.getShortDescription())
                .fullDescription(product.getFullDescription())
                .seller(toSeller(product.getSeller()))
                .brand(toBrand(product.getBrand()))
                .status(product.getStatus())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .detail(toDetail(product.getDetail()))
                .price(toPrice(product.getPrice()))
                .categories(product.getCategories().stream()
                        .map(this::toCategory)
                        .collect(Collectors.toList()))
                .optionGroups(product.getOptionGroups().stream()
                        .map(this::toOptionGroup)
                        .collect(Collectors.toList()))
                .images(product.getImages().stream()
                        .map(this::toImage)
                        .collect(Collectors.toList()))
                .tags(product.getTags().stream()
                        .map(this::toTag)
                        .collect(Collectors.toList()))
                .rating(toRatingSummary(product.getReviews()))
                .build();
    }

    public ProductDto.RatingSummary toRatingSummary(List<ReviewEntity> reviews) {
        int totalRating = 0;
        Map<String, Integer> distribution = new HashMap<>();

        for (ReviewEntity review : reviews) {
            int rating = review.getRating();
            totalRating += rating;
            distribution.merge(String.valueOf(rating), 1, Integer::sum);
        }

        double average = reviews.isEmpty() ? 0.0 : (double) totalRating / reviews.size();
        int count = reviews.size();

        return ProductDto.RatingSummary.builder()
                .average(average)
                .count(count)
                .distribution(distribution)
                .build();
    }

    public ProductEntity toProductEntity(ProductCreateRequest request) {
        return ProductEntity.builder()
                .name(request.getName())
                .slug(request.getSlug())
                .shortDescription(request.getShortDescription())
                .fullDescription(request.getFullDescription())
                .status(request.getStatus())
                .build();
    }

    public ProductDetailEntity toProductDetailEntity(ProductCreateRequest.ProductDetail detail, ProductEntity product) {
        return ProductDetailEntity.builder()
                .product(product)
                .weight(detail.getWeight())
                .dimensions(detail.getDimensions())
                .materials(detail.getMaterials())
                .countryOfOrigin(detail.getCountryOfOrigin())
                .warrantyInfo(detail.getWarrantyInfo())
                .careInstructions(detail.getCareInstructions())
                .additionalInfo(detail.getAdditionalInfo())
                .build();
    }

    public ProductPriceEntity toProductPriceEntity(ProductCreateRequest.ProductPrice price, ProductEntity product) {
        return ProductPriceEntity.builder()
                .product(product)
                .basePrice(price.getBasePrice())
                .salePrice(price.getSalePrice())
                .currency(price.getCurrency())
                .taxRate(price.getTaxRate())
                .build();
    }

    public ProductOptionGroupEntity toOptionGroupEntity(ProductCreateRequest.ProductOptionGroup optionGroup, ProductEntity product) {
        return ProductOptionGroupEntity.builder()
                .product(product)
                .name(optionGroup.getName())
                .displayOrder(optionGroup.getDisplayOrder())
                .build();
    }

    public ProductOptionEntity toProductOptionEntity(ProductCreateRequest.ProductOption option, ProductOptionGroupEntity optionGroup) {
        return ProductOptionEntity.builder()
                .optionGroup(optionGroup)
                .name(option.getName())
                .additionalPrice(option.getAdditionalPrice())
                .sku(option.getSku())
                .stock(option.getStock())
                .displayOrder(option.getDisplayOrder())
                .build();
    }

    public ProductImageEntity toProductImageEntity(ProductCreateRequest.ProductImage image, ProductEntity product, ProductOptionEntity option) {
        return ProductImageEntity.builder()
                .product(product)
                .url(image.getUrl())
                .altText(image.getAltText())
                .isPrimary(image.getIsPrimary())
                .displayOrder(image.getDisplayOrder())
                .option(option)
                .build();
    }

    private ProductDto.Seller toSeller(SellerEntity seller) {
        return ProductDto.Seller.builder()
                .id(seller.getId())
                .name(seller.getName())
                .description(seller.getDescription())
                .rating(seller.getRating())
                .logoUrl(seller.getLogoUrl())
                .contactEmail(seller.getContactEmail())
                .contactPhone(seller.getContactPhone())
                .build();
    }

    private ProductDto.Brand toBrand(BrandEntity brand) {
        return ProductDto.Brand.builder()
                .id(brand.getId())
                .name(brand.getName())
                .description(brand.getDescription())
                .logoUrl(brand.getLogoUrl())
                .website(brand.getWebsite())
                .build();
    }

    public ProductDto.Image toImage(ProductImageEntity image) {
        return ProductDto.Image.builder()
                .id(image.getId())
                .url(image.getUrl())
                .altText(image.getAltText())
                .isPrimary(image.getIsPrimary())
                .displayOrder(image.getDisplayOrder())
                .optionId(image.getOption() == null ? null : image.getOption().getId())
                .build();
    }

    private ProductDto.Detail toDetail(ProductDetailEntity detail) {
        return ProductDto.Detail.builder()
                .additionalInfo(detail.getAdditionalInfo())
                .careInstructions(detail.getCareInstructions())
                .countryOfOrigin(detail.getCountryOfOrigin())
                .dimensions(detail.getDimensions())
                .materials(detail.getMaterials())
                .weight(detail.getWeight())
                .build();
    }

    private ProductDto.Price toPrice(ProductPriceEntity price) {
        return ProductDto.Price.builder()
                .basePrice(price.getCostPrice())
                .salePrice(price.getSalePrice())
                .taxRate(price.getTaxRate())
                .currency(price.getCurrency())
                .build();
    }

    private ProductDto.OptionGroup toOptionGroup(ProductOptionGroupEntity optionGroup) {
        return ProductDto.OptionGroup.builder()
                .id(optionGroup.getId())
                .name(optionGroup.getName())
                .displayOrder(optionGroup.getDisplayOrder())
                .options(optionGroup.getOptions().stream()
                        .map(this::toOption)
                        .collect(Collectors.toList()))
                .build();
    }

    public ProductDto.Option toOption(ProductOptionEntity option) {
        return ProductDto.Option.builder()
                .id(option.getId())
                .optionGroupId(option.getOptionGroup() == null ? null : option.getOptionGroup().getId())
                .name(option.getName())
                .additionalPrice(option.getAdditionalPrice())
                .sku(option.getSku())
                .stock(option.getStock())
                .displayOrder(option.getDisplayOrder())
                .build();
    }

    private ProductDto.Category toCategory(CategoryEntity category) {
        return ProductDto.Category.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .parent(toParentCategory(category.getParent()))
                .build();
    }

    public ProductDto.ParentCategory toParentCategory(CategoryEntity parent) {
        if (parent == null) {
            return null;
        }
        return ProductDto.ParentCategory.builder()
                .id(parent.getId())
                .name(parent.getName())
                .slug(parent.getSlug())
                .build();
    }

    private ProductDto.Tag toTag(TagEntity tag) {
        return ProductDto.Tag.builder()
                .id(tag.getId())
                .name(tag.getName())
                .slug(tag.getSlug())
                .build();
    }
}
