package com.example.cqrs.domain.product.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProductEntity is a Querydsl query type for ProductEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProductEntity extends EntityPathBase<ProductEntity> {

    private static final long serialVersionUID = -438140356L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProductEntity productEntity = new QProductEntity("productEntity");

    public final com.example.cqrs.domain.main.db.entity.QBrandEntity brand;

    public final ListPath<com.example.cqrs.domain.category.db.entity.CategoryEntity, com.example.cqrs.domain.category.db.entity.QCategoryEntity> categories = this.<com.example.cqrs.domain.category.db.entity.CategoryEntity, com.example.cqrs.domain.category.db.entity.QCategoryEntity>createList("categories", com.example.cqrs.domain.category.db.entity.CategoryEntity.class, com.example.cqrs.domain.category.db.entity.QCategoryEntity.class, PathInits.DIRECT2);

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final QProductDetailEntity detail;

    public final StringPath fullDescription = createString("fullDescription");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final ListPath<ProductImageEntity, QProductImageEntity> images = this.<ProductImageEntity, QProductImageEntity>createList("images", ProductImageEntity.class, QProductImageEntity.class, PathInits.DIRECT2);

    public final StringPath name = createString("name");

    public final ListPath<ProductOptionGroupEntity, QProductOptionGroupEntity> optionGroups = this.<ProductOptionGroupEntity, QProductOptionGroupEntity>createList("optionGroups", ProductOptionGroupEntity.class, QProductOptionGroupEntity.class, PathInits.DIRECT2);

    public final QProductPriceEntity price;

    public final ListPath<com.example.cqrs.domain.review.db.entity.ReviewEntity, com.example.cqrs.domain.review.db.entity.QReviewEntity> reviews = this.<com.example.cqrs.domain.review.db.entity.ReviewEntity, com.example.cqrs.domain.review.db.entity.QReviewEntity>createList("reviews", com.example.cqrs.domain.review.db.entity.ReviewEntity.class, com.example.cqrs.domain.review.db.entity.QReviewEntity.class, PathInits.DIRECT2);

    public final com.example.cqrs.domain.main.db.entity.QSellerEntity seller;

    public final StringPath shortDescription = createString("shortDescription");

    public final StringPath slug = createString("slug");

    public final EnumPath<com.example.cqrs.domain.product.enums.ProductStatus> status = createEnum("status", com.example.cqrs.domain.product.enums.ProductStatus.class);

    public final ListPath<com.example.cqrs.domain.main.db.entity.TagEntity, com.example.cqrs.domain.main.db.entity.QTagEntity> tags = this.<com.example.cqrs.domain.main.db.entity.TagEntity, com.example.cqrs.domain.main.db.entity.QTagEntity>createList("tags", com.example.cqrs.domain.main.db.entity.TagEntity.class, com.example.cqrs.domain.main.db.entity.QTagEntity.class, PathInits.DIRECT2);

    public final DateTimePath<java.time.LocalDateTime> updatedAt = createDateTime("updatedAt", java.time.LocalDateTime.class);

    public QProductEntity(String variable) {
        this(ProductEntity.class, forVariable(variable), INITS);
    }

    public QProductEntity(Path<? extends ProductEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProductEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProductEntity(PathMetadata metadata, PathInits inits) {
        this(ProductEntity.class, metadata, inits);
    }

    public QProductEntity(Class<? extends ProductEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.brand = inits.isInitialized("brand") ? new com.example.cqrs.domain.main.db.entity.QBrandEntity(forProperty("brand")) : null;
        this.detail = inits.isInitialized("detail") ? new QProductDetailEntity(forProperty("detail"), inits.get("detail")) : null;
        this.price = inits.isInitialized("price") ? new QProductPriceEntity(forProperty("price"), inits.get("price")) : null;
        this.seller = inits.isInitialized("seller") ? new com.example.cqrs.domain.main.db.entity.QSellerEntity(forProperty("seller")) : null;
    }

}

