package com.example.cqrs.domain.product.db.repository;

import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.product.db.entity.ProductImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImageEntity, Long> {

}
