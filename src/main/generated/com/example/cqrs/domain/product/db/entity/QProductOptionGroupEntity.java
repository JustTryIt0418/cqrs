package com.example.cqrs.domain.product.db.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QProductOptionGroupEntity is a Querydsl query type for ProductOptionGroupEntity
 */
@SuppressWarnings("this-escape")
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProductOptionGroupEntity extends EntityPathBase<ProductOptionGroupEntity> {

    private static final long serialVersionUID = 1636073364L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QProductOptionGroupEntity productOptionGroupEntity = new QProductOptionGroupEntity("productOptionGroupEntity");

    public final NumberPath<Integer> displayOrder = createNumber("displayOrder", Integer.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public final ListPath<ProductOptionEntity, QProductOptionEntity> options = this.<ProductOptionEntity, QProductOptionEntity>createList("options", ProductOptionEntity.class, QProductOptionEntity.class, PathInits.DIRECT2);

    public final QProductEntity product;

    public QProductOptionGroupEntity(String variable) {
        this(ProductOptionGroupEntity.class, forVariable(variable), INITS);
    }

    public QProductOptionGroupEntity(Path<? extends ProductOptionGroupEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QProductOptionGroupEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QProductOptionGroupEntity(PathMetadata metadata, PathInits inits) {
        this(ProductOptionGroupEntity.class, metadata, inits);
    }

    public QProductOptionGroupEntity(Class<? extends ProductOptionGroupEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.product = inits.isInitialized("product") ? new QProductEntity(forProperty("product"), inits.get("product")) : null;
    }

}

