package com.example.cqrs.domain.product.service;

import com.example.cqrs.domain.product.controller.model.ProductCreateRequest;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import com.example.cqrs.domain.product.controller.model.ProductListRequest;
import com.example.cqrs.domain.product.controller.model.ProductListResponse;
import com.example.cqrs.domain.product.controller.model.ProductOptionRequest;
import com.example.cqrs.domain.product.controller.model.ProductUpdateRequest;

public interface ProductService {

    ProductDto.Product createProduct(ProductCreateRequest request);

    ProductDto.Product updateProduct(Long id, ProductUpdateRequest request);

    Void deleteProduct(Long id);

    ProductListResponse getProducts(ProductListRequest request);

    ProductDto.Product getProduct(Long id);

    ProductDto.Option createOption(Long productId, ProductOptionRequest request);

    ProductDto.Option updateOption(Long productId, Long optionId, ProductOptionRequest request);

    Void deleteOption(Long productId, Long optionId);

    ProductDto.Image createProductImage(Long productId, ProductCreateRequest.ProductImage request);
}
