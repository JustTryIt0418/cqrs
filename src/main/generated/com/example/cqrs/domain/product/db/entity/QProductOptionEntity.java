package com.example.cqrs.domain.product.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProductOptionEntity is a Querydsl query type for ProductOptionEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProductOptionEntity extends EntityPathBase<ProductOptionEntity> {

    private static final long serialVersionUID = 1776362577L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProductOptionEntity productOptionEntity = new QProductOptionEntity("productOptionEntity");

    public final NumberPath<java.math.BigDecimal> additionalPrice = createNumber("additionalPrice", java.math.BigDecimal.class);

    public final NumberPath<Integer> displayOrder = createNumber("displayOrder", Integer.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public final QProductOptionGroupEntity optionGroup;

    public final StringPath sku = createString("sku");

    public final NumberPath<Integer> stock = createNumber("stock", Integer.class);

    public QProductOptionEntity(String variable) {
        this(ProductOptionEntity.class, forVariable(variable), INITS);
    }

    public QProductOptionEntity(Path<? extends ProductOptionEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProductOptionEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProductOptionEntity(PathMetadata metadata, PathInits inits) {
        this(ProductOptionEntity.class, metadata, inits);
    }

    public QProductOptionEntity(Class<? extends ProductOptionEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.optionGroup = inits.isInitialized("optionGroup") ? new QProductOptionGroupEntity(forProperty("optionGroup"), inits.get("optionGroup")) : null;
    }

}

