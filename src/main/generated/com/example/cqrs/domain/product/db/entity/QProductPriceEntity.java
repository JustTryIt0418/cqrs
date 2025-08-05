package com.example.cqrs.domain.product.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProductPriceEntity is a Querydsl query type for ProductPriceEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProductPriceEntity extends EntityPathBase<ProductPriceEntity> {

    private static final long serialVersionUID = -1332865069L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProductPriceEntity productPriceEntity = new QProductPriceEntity("productPriceEntity");

    public final NumberPath<java.math.BigDecimal> basePrice = createNumber("basePrice", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> costPrice = createNumber("costPrice", java.math.BigDecimal.class);

    public final EnumPath<com.example.cqrs.domain.product.enums.Currency> currency = createEnum("currency", com.example.cqrs.domain.product.enums.Currency.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final QProductEntity product;

    public final NumberPath<java.math.BigDecimal> salePrice = createNumber("salePrice", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> taxRate = createNumber("taxRate", java.math.BigDecimal.class);

    public QProductPriceEntity(String variable) {
        this(ProductPriceEntity.class, forVariable(variable), INITS);
    }

    public QProductPriceEntity(Path<? extends ProductPriceEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProductPriceEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProductPriceEntity(PathMetadata metadata, PathInits inits) {
        this(ProductPriceEntity.class, metadata, inits);
    }

    public QProductPriceEntity(Class<? extends ProductPriceEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.product = inits.isInitialized("product") ? new QProductEntity(forProperty("product"), inits.get("product")) : null;
    }

}

