package com.example.cqrs.domain.product.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProductDetailEntity is a Querydsl query type for ProductDetailEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProductDetailEntity extends EntityPathBase<ProductDetailEntity> {

    private static final long serialVersionUID = 875847469L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProductDetailEntity productDetailEntity = new QProductDetailEntity("productDetailEntity");

    public final MapPath<String, Object, SimplePath<Object>> additionalInfo = this.<String, Object, SimplePath<Object>>createMap("additionalInfo", String.class, Object.class, SimplePath.class);

    public final StringPath careInstructions = createString("careInstructions");

    public final StringPath countryOfOrigin = createString("countryOfOrigin");

    public final MapPath<String, Object, SimplePath<Object>> dimensions = this.<String, Object, SimplePath<Object>>createMap("dimensions", String.class, Object.class, SimplePath.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath materials = createString("materials");

    public final QProductEntity product;

    public final StringPath warrantyInfo = createString("warrantyInfo");

    public final NumberPath<java.math.BigDecimal> weight = createNumber("weight", java.math.BigDecimal.class);

    public QProductDetailEntity(String variable) {
        this(ProductDetailEntity.class, forVariable(variable), INITS);
    }

    public QProductDetailEntity(Path<? extends ProductDetailEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProductDetailEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProductDetailEntity(PathMetadata metadata, PathInits inits) {
        this(ProductDetailEntity.class, metadata, inits);
    }

    public QProductDetailEntity(Class<? extends ProductDetailEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.product = inits.isInitialized("product") ? new QProductEntity(forProperty("product"), inits.get("product")) : null;
    }

}

