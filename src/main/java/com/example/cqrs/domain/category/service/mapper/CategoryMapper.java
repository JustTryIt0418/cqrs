package com.example.cqrs.domain.category.service.mapper;

import com.example.cqrs.domain.category.controller.model.CategoryDto;
import com.example.cqrs.domain.category.db.entity.CategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryDto.Category toCategoryDto(CategoryEntity category) {
        return CategoryDto.Category.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .level(category.getLevel())
                .imageUrl(category.getImageUrl())
                .build();
    }

    public CategoryDto.Detail toCategoryDetail(CategoryEntity category) {
        return CategoryDto.Detail.builder()

                .build();
    }
}
