package com.example.cqrs.domain.category.service;

import com.example.cqrs.common.dto.PaginationDto;
import com.example.cqrs.common.error.ErrorCode;
import com.example.cqrs.common.exception.ApiException;
import com.example.cqrs.domain.category.controller.model.CategoryDto;
import com.example.cqrs.domain.category.controller.model.CategoryProductsRequest;
import com.example.cqrs.domain.category.db.entity.CategoryEntity;
import com.example.cqrs.domain.category.db.repository.CategoryRepository;
import com.example.cqrs.domain.category.service.mapper.CategoryMapper;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.product.db.repository.ProductRepository;
import com.example.cqrs.domain.product.service.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final CategoryMapper categoryMapper;
    private final ProductMapper productMapper;

    @Override
    public List<CategoryDto.Category> getCategories(Integer level) {
        int finalLevel;

        if (Objects.isNull(level)) {
            finalLevel = 1;
        } else {
            finalLevel = level;
        }

        List<CategoryEntity> categories = categoryRepository.findAll();

        // 최상위 카테고리 리스트 생성
        List<CategoryEntity> rootCategories = categories.stream()
                .filter(category -> Objects.equals(category.getLevel(), finalLevel))
                .collect(Collectors.toList());

        // 자식 카테고리 맵 생성
        Map<Long, List<CategoryEntity>> childrenMap = categories.stream()
                .filter(category -> category.getParent() != null)
                .collect(Collectors.groupingBy(category -> category.getParent().getId()));

        return rootCategories.stream()
                .map(root -> convertToTreeResponse(root, childrenMap))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto.CategoryProducts getCategoryProducts(Long categoryId, CategoryProductsRequest request) {
        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "Category id : "+ categoryId));

        Page<ProductEntity> productPage;
        Pageable pageable = PaginationDto.toPageable(request.getPage(), request.getPerPage(), request.getSort());

        if (Boolean.TRUE.equals(request.getIncludeSubcategories())) {
            List<Long> categoryIds = collectSubcategoryIds(categoryId);
            productPage = productRepository.findByCategoriesIdIn(categoryIds, pageable);
        } else {
            productPage = productRepository.findByCategoriesId(categoryId, pageable);
        }

        return CategoryDto.CategoryProducts.builder()
                .category(categoryMapper.toCategoryDetail(category))
                .items(productPage.getContent().stream()
                        .map(productMapper::toProductSummary)
                        .collect(Collectors.toList()))
                .pagination(
                        PaginationDto.PaginationInfo.builder()
                                .totalItems(productPage.getTotalElements())
                                .totalPages(productPage.getTotalPages())
                                .currentPage(productPage.getNumber() + 1)
                                .perPage(productPage.getSize())
                                .build())
                .build();
    }

    public List<Long> collectSubcategoryIds(Long rootCategoryId) {
        List<Long> result = new ArrayList<>();
        result.add(rootCategoryId); // 루트 카테고리 포함

        // 전체 카테고리 조회
        List<CategoryEntity> allCategories = categoryRepository.findAll();

        // 부모 ID -> 자식 카테고리 리스트 매핑
        Map<Long, List<CategoryEntity>> childrenMap = allCategories.stream()
                .filter(category -> !Objects.isNull(category))
                .collect(Collectors.groupingBy(category -> category.getParent().getId()));

        // 재귀적으로 하위 카테고리 ID 수집
        collectChildCategoryIds(rootCategoryId, childrenMap, result);

        return result;
    }

    private void collectChildCategoryIds(Long categoryId, Map<Long, List<CategoryEntity>> childrenMap, List<Long> result) {
        List<CategoryEntity> children = childrenMap.getOrDefault(categoryId, new ArrayList<>());
        for (CategoryEntity child : children) {
            result.add(child.getId());
            collectChildCategoryIds(child.getId(), childrenMap, result);
        }
    }

    private CategoryDto.Category convertToTreeResponse(CategoryEntity category, Map<Long, List<CategoryEntity>> childrenMap) {
        CategoryDto.Category responseDto = categoryMapper.toCategoryDto(category);

        List<CategoryEntity> children = childrenMap.getOrDefault(category.getId(), new ArrayList<>());
        if (!children.isEmpty()) {
            List<CategoryDto.Category> childrenDto = children.stream()
                    .map(child -> convertToTreeResponse(child, childrenMap))
                    .collect(Collectors.toList());
            responseDto.setChildren(childrenDto);
        }

        return responseDto;
    }
}
