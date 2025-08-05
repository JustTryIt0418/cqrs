package com.example.cqrs.domain.main.db.repository;

import com.example.cqrs.domain.main.db.entity.BrandEntity;
import com.example.cqrs.domain.main.db.entity.TagEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<TagEntity, Long> {
}
