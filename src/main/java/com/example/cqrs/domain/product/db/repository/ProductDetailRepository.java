package com.example.cqrs.domain.product.db.repository;

import com.example.cqrs.domain.product.db.entity.ProductDetailEntity;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDetailRepository extends JpaRepository<ProductDetailEntity, Long> {

}
