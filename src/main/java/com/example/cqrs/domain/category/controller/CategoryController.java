package com.example.cqrs.domain.category.controller;

import com.example.cqrs.common.response.ApiResponse;
import com.example.cqrs.domain.category.controller.model.CategoryDto;
import com.example.cqrs.domain.category.controller.model.CategoryProductsRequest;
import com.example.cqrs.domain.category.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ApiResponse<List<CategoryDto.Category>> getCategories(
            @RequestParam(required = false) Integer level
    ) {
        return ApiResponse.ok(
                categoryService.getCategories(level),
                "카테고리 목록을 성공적으로 조회했습니다."
        );
    }

    @GetMapping("/{id}/products")
    public ApiResponse<CategoryDto.CategoryProducts> getCategoryProducts(
            @PathVariable("id") Long categoryId,
            @ParameterObject CategoryProductsRequest request
    ) {
        return ApiResponse.ok(
                categoryService.getCategoryProducts(categoryId, request),
                "카테고리 상품 목록을 성공적으로 조회했습니다."
        );
    }

}
