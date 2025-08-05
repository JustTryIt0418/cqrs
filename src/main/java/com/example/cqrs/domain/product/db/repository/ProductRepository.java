package com.example.cqrs.domain.product.db.repository;

import com.example.cqrs.domain.product.db.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    Page<ProductEntity> findAll(Specification<ProductEntity> spec, Pageable pageable);

    Page<ProductEntity> findByCategoriesIdIn(List<Long> categoryIds, Pageable pageable);

    Page<ProductEntity> findByCategoriesId(Long categoryId, Pageable pageable);
}
