package com.example.cqrs.domain.main.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QSellerEntity is a Querydsl query type for SellerEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSellerEntity extends EntityPathBase<SellerEntity> {

    private static final long serialVersionUID = 504380662L;

    public static final QSellerEntity sellerEntity = new QSellerEntity("sellerEntity");

    public final StringPath contactEmail = createString("contactEmail");

    public final StringPath contactPhone = createString("contactPhone");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath logoUrl = createString("logoUrl");

    public final StringPath name = createString("name");

    public final ListPath<com.example.cqrs.domain.product.db.entity.ProductEntity, com.example.cqrs.domain.product.db.entity.QProductEntity> products = this.<com.example.cqrs.domain.product.db.entity.ProductEntity, com.example.cqrs.domain.product.db.entity.QProductEntity>createList("products", com.example.cqrs.domain.product.db.entity.ProductEntity.class, com.example.cqrs.domain.product.db.entity.QProductEntity.class, PathInits.DIRECT2);

    public final NumberPath<java.math.BigDecimal> rating = createNumber("rating", java.math.BigDecimal.class);

    public QSellerEntity(String variable) {
        super(SellerEntity.class, forVariable(variable));
    }

    public QSellerEntity(Path<? extends SellerEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSellerEntity(PathMetadata metadata) {
        super(SellerEntity.class, metadata);
    }

}

