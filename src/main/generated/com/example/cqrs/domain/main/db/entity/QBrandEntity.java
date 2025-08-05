package com.example.cqrs.domain.main.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QBrandEntity is a Querydsl query type for BrandEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBrandEntity extends EntityPathBase<BrandEntity> {

    private static final long serialVersionUID = 886586134L;

    public static final QBrandEntity brandEntity = new QBrandEntity("brandEntity");

    public final StringPath description = createString("description");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath logoUrl = createString("logoUrl");

    public final StringPath name = createString("name");

    public final ListPath<com.example.cqrs.domain.product.db.entity.ProductEntity, com.example.cqrs.domain.product.db.entity.QProductEntity> products = this.<com.example.cqrs.domain.product.db.entity.ProductEntity, com.example.cqrs.domain.product.db.entity.QProductEntity>createList("products", com.example.cqrs.domain.product.db.entity.ProductEntity.class, com.example.cqrs.domain.product.db.entity.QProductEntity.class, PathInits.DIRECT2);

    public final StringPath slug = createString("slug");

    public final StringPath website = createString("website");

    public QBrandEntity(String variable) {
        super(BrandEntity.class, forVariable(variable));
    }

    public QBrandEntity(Path<? extends BrandEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBrandEntity(PathMetadata metadata) {
        super(BrandEntity.class, metadata);
    }

}

