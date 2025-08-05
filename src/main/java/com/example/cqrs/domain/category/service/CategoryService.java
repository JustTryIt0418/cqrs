package com.example.cqrs.domain.category.service;

import com.example.cqrs.domain.category.controller.model.CategoryDto;
import com.example.cqrs.domain.category.controller.model.CategoryProductsRequest;

import java.util.List;

public interface CategoryService {

    List<CategoryDto.Category> getCategories(Integer level);

    CategoryDto.CategoryProducts getCategoryProducts(Long categoryId, CategoryProductsRequest request);
}
