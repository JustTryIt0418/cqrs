package com.example.cqrs.domain.product.controller;

import com.example.cqrs.common.response.ApiResponse;
import com.example.cqrs.domain.product.controller.model.ProductCreateRequest;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import com.example.cqrs.domain.product.controller.model.ProductListRequest;
import com.example.cqrs.domain.product.controller.model.ProductListResponse;
import com.example.cqrs.domain.product.controller.model.ProductOptionRequest;
import com.example.cqrs.domain.product.controller.model.ProductUpdateRequest;
import com.example.cqrs.domain.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDto.Product>> registerProduct(
            @Valid
            @RequestBody ProductCreateRequest request
    ) {
        ProductDto.Product createdProduct = productService.createProduct(request);
        String message = "상품이 성공적으로 등록되었습니다.";

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(createdProduct, message));
    }

    @GetMapping
    public ApiResponse<ProductListResponse> getProducts(
            @Valid
            @ParameterObject ProductListRequest request
    ) {
        return ApiResponse.ok(
                productService.getProducts(request),
                "상품 목록을 성공적으로 조회했습니다."
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductDto.Product> getProduct(
            @PathVariable("id") Long id
    ) {
        return ApiResponse.ok(
                productService.getProduct(id),
                "상품 상세 정보를 성공적으로 조회했습니다."
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductDto.Product> updateProduct(
            @PathVariable("id") Long id,
            @Valid
            @RequestBody ProductUpdateRequest request
    ) {
        return ApiResponse.ok(
                productService.updateProduct(id, request),
                "상품이 성공적으로 수정되었습니다."
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProduct(
            @PathVariable("id") Long id
    ) {
        return ApiResponse.ok(
                productService.deleteProduct(id),
                "상품이 성공적으로 삭제되었습니다."
        );
    }

    @PostMapping("/{id}/options")
    public ResponseEntity<ApiResponse<ProductDto.Option>> createOption(
            @PathVariable("id") Long productId,
            @Valid
            @RequestBody ProductOptionRequest request
    ) {
        ProductDto.Option option = productService.createOption(productId, request);
        String message = "상품 옵션이 성공적으로 추가되었습니다.";

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(option, message));
    }

    @PutMapping("/{id}/options/{optionId}")
    public ApiResponse<ProductDto.Option> updateOption(
            @PathVariable("id") Long productId,
            @PathVariable("optionId") Long optionId,
            @Valid
            @RequestBody ProductOptionRequest request
    ) {
        ProductDto.Option option = productService.updateOption(productId, optionId, request);
        String message = "상품 옵션이 성공적으로 수정되었습니다.";

        return ApiResponse.ok(option, message);
    }

    @DeleteMapping("/{id}/options/{optionId}")
    public ApiResponse<Void> deleteOption(
            @PathVariable("id") Long productId,
            @PathVariable("optionId") Long optionId
    ) {
        return ApiResponse.ok(
                productService.deleteOption(productId, optionId),
                "상품 옵션이 성공적으로 삭제되었습니다."
        );
    }

    @PostMapping("/{id}/images")
    public ResponseEntity<ApiResponse<ProductDto.Image>> createProductImage(
            @PathVariable("id") Long productId,
            @Valid
            @RequestBody ProductCreateRequest.ProductImage request
    ) {
        ProductDto.Image image = productService.createProductImage(productId, request);
        String message = "상품 이미지가 성공적으로 추가되었습니다.";

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(image, message));
    }
}
