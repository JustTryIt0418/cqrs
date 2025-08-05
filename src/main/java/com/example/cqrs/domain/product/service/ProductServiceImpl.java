package com.example.cqrs.domain.product.service;

import com.example.cqrs.common.dto.PaginationDto;
import com.example.cqrs.common.error.ErrorCode;
import com.example.cqrs.common.exception.ApiException;
import com.example.cqrs.domain.category.db.entity.CategoryEntity;
import com.example.cqrs.domain.category.db.repository.CategoryRepository;
import com.example.cqrs.domain.category.service.CategoryService;
import com.example.cqrs.domain.main.db.entity.BrandEntity;
import com.example.cqrs.domain.main.db.entity.SellerEntity;
import com.example.cqrs.domain.main.db.entity.TagEntity;
import com.example.cqrs.domain.main.db.repository.BrandRepository;
import com.example.cqrs.domain.main.db.repository.SellerRepository;
import com.example.cqrs.domain.main.db.repository.TagRepository;
import com.example.cqrs.domain.product.controller.model.ProductCreateRequest;
import com.example.cqrs.domain.product.controller.model.ProductDto;
import com.example.cqrs.domain.product.controller.model.ProductListRequest;
import com.example.cqrs.domain.product.controller.model.ProductListResponse;
import com.example.cqrs.domain.product.controller.model.ProductOptionRequest;
import com.example.cqrs.domain.product.controller.model.ProductUpdateRequest;
import com.example.cqrs.domain.product.db.entity.ProductDetailEntity;
import com.example.cqrs.domain.product.db.entity.ProductEntity;
import com.example.cqrs.domain.product.db.entity.ProductImageEntity;
import com.example.cqrs.domain.product.db.entity.ProductOptionEntity;
import com.example.cqrs.domain.product.db.entity.ProductOptionGroupEntity;
import com.example.cqrs.domain.product.db.entity.ProductPriceEntity;
import com.example.cqrs.domain.product.db.repository.ProductImageRepository;
import com.example.cqrs.domain.product.db.repository.ProductOptionGroupRepository;
import com.example.cqrs.domain.product.db.repository.ProductOptionRepository;
import com.example.cqrs.domain.product.db.repository.ProductRepository;
import com.example.cqrs.domain.product.db.repository.ProductSpecification;
import com.example.cqrs.domain.product.enums.ProductStatus;
import com.example.cqrs.domain.product.service.mapper.ProductMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final CategoryService categoryService;
    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ProductOptionGroupRepository optionGroupRepository;
    private final ProductOptionRepository optionRepository;
    private final ProductImageRepository imageRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductDto.Product createProduct(ProductCreateRequest request) {
        log.info("ProductRegisterRequest : {}", request);

        ProductEntity product = productMapper.toProductEntity(request);

        // 연관 관계 설정
        // Seller
        SellerEntity seller = sellerRepository.findById(request.getSellerId())
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "seller id : " + request.getSellerId()));
        product.setSeller(seller);

        // Brand
        BrandEntity brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "brand id : " + request.getBrandId()));
        product.setBrand(brand);

        // 상품 생성, ID 획득
        product = productRepository.save(product);

        // 연관 관계 설정
        // ProductDetail
        ProductDetailEntity productDetail = productMapper.toProductDetailEntity(request.getDetail(), product);
        product.setDetail(productDetail);

        // ProductPrice
        ProductPriceEntity productPrice = productMapper.toProductPriceEntity(request.getPrice(), product);
        product.setPrice(productPrice);

        // Categories
        List<Long> categoryIds = request.getCategories().stream()
                .map(ProductCreateRequest.ProductCategory::getCategoryId)
                .toList();
        List<CategoryEntity> categories = categoryRepository.findAllById(categoryIds);
        product.getCategories().addAll(categories);

        // OptionGroups and Options
        for (ProductCreateRequest.ProductOptionGroup optionGroupDto : request.getOptionGroups()) {
            ProductOptionGroupEntity optionGroupEntity = productMapper.toOptionGroupEntity(optionGroupDto, product);

            if (optionGroupDto.getOptions() != null && !optionGroupDto.getOptions().isEmpty()) {
                List<ProductOptionEntity> options = optionGroupDto.getOptions().stream()
                        .map(option -> productMapper.toProductOptionEntity(option, optionGroupEntity))
                        .collect(Collectors.toList());
                optionGroupEntity.getOptions().addAll(options);
            }

            product.addOptionGroup(optionGroupEntity);
        }

        // ProductImages
        for (ProductCreateRequest.ProductImage imageDto : request.getImages()) {
            ProductOptionEntity productOption = null;
            if (imageDto.getOptionId() != null) {
                productOption = optionRepository.findById(imageDto.getOptionId())
                        .orElse(null);
            }

            ProductImageEntity imageEntity = productMapper.toProductImageEntity(imageDto, product, productOption);
            product.addImage(imageEntity);
        }

        // Tags
        List<Long> tagIds = request.getTags();
        List<TagEntity> tags = tagRepository.findAllById(tagIds);
        product.getTags().addAll(tags);

        // 최종적으로 상품 엔티티 저장
        product = productRepository.save(product);

        return productMapper.toProduct(product);
    }

    @Override
    @Transactional
    public ProductDto.Product updateProduct(Long id, ProductUpdateRequest request) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "product id: " + id));

        // Seller
        SellerEntity seller = sellerRepository.findById(request.getSellerId())
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "seller id: " + request.getSellerId()));
        product.setSeller(seller);

        // Brand
        BrandEntity brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "brand id: " + request.getBrandId()));
        product.setBrand(brand);

        // ProductDetail
        ProductDetailEntity productDetail = productMapper.toProductDetailEntity(request.getDetail(), product);
        product.setDetail(productDetail);

        // ProductPrice
        ProductPriceEntity productPrice = productMapper.toProductPriceEntity(request.getPrice(), product);
        product.setPrice(productPrice);

        // Categories
        List<Long> categoryIds = request.getCategories().stream()
                .map(ProductCreateRequest.ProductCategory::getCategoryId)
                .toList();
        List<CategoryEntity> categories = categoryRepository.findAllById(categoryIds);
        product.getCategories().addAll(categories);

        // Tags
        List<Long> tagIds = request.getTags();
        List<TagEntity> tags = tagRepository.findAllById(tagIds);
        product.getTags().addAll(tags);

        product = productRepository.save(product);

        return productMapper.toProduct(product);
    }

    @Override
    @Transactional
    public Void deleteProduct(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "product id: " + id));
        product.setStatus(ProductStatus.DELETED);

        productRepository.save(product);

        return null;
    }

    @Override
    public ProductListResponse getProducts(ProductListRequest request) {
        Specification<ProductEntity> spec = getSpecification(request);
        Pageable pageable = PaginationDto.toPageable(request.getPage(), request.getPerPage(), request.getSort());

        Page<ProductEntity> productPage = productRepository.findAll(spec, pageable);
        List<ProductDto.ProductSummary> productSummaries = productPage.getContent().stream()
                .map(productMapper::toProductSummary)
                .toList();

        return ProductListResponse.builder()
                .items(productSummaries)
                .pagination(
                        PaginationDto.PaginationInfo.builder()
                                .totalItems(productPage.getTotalElements())
                                .totalPages(productPage.getTotalPages())
                                .currentPage(productPage.getNumber() + 1)
                                .perPage(productPage.getSize())
                                .build()
                )
                .build();
    }

    @Override
    public ProductDto.Product getProduct(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "요청한 상품을 찾을 수 없습니다."));

        ProductDto.Product productDetail = productMapper.toProduct(product);
        setRelatedProducts(productDetail);

        return productDetail;
    }

    @Override
    @Transactional
    public ProductDto.Option createOption(Long productId, ProductOptionRequest request) {
        ProductOptionGroupEntity optionGroup = optionGroupRepository.findByIdAndProductId(request.getOptionGroupId(), productId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "option group id: " + request.getOptionGroupId()));

        ProductCreateRequest.ProductOption optionDto = ProductCreateRequest.ProductOption.builder()
                .name(request.getName())
                .additionalPrice(request.getAdditionalPrice())
                .sku(request.getSku())
                .stock(request.getStock())
                .displayOrder(request.getDisplayOrder())
                .build();

        ProductOptionEntity option = productMapper.toProductOptionEntity(optionDto, optionGroup);
        option.setOptionGroup(optionGroup);
        option = optionRepository.save(option);

        return productMapper.toOption(option);
    }

    @Override
    @Transactional
    public ProductDto.Option updateOption(Long productId, Long optionId, ProductOptionRequest request) {
        ProductOptionEntity option = optionRepository.findById(optionId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "option id: " + optionId));

        if (option.getOptionGroup().getProduct().getId().equals(productId)) {
            throw new ApiException(ErrorCode.INVALID_INPUT, "옵션이 해당 상품에 속하지 않습니다. product id: " + productId);
        }

        option.setName(request.getName());
        option.setAdditionalPrice(request.getAdditionalPrice());
        option.setSku(request.getSku());
        option.setStock(request.getStock());
        option.setDisplayOrder(request.getDisplayOrder());
        option = optionRepository.save(option);

        return productMapper.toOption(option);
    }

    @Override
    @Transactional
    public Void deleteOption(Long productId, Long optionId) {
        ProductOptionEntity option = optionRepository.findById(optionId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "option id: " + optionId));

        if (option.getOptionGroup().getProduct().getId().equals(productId)) {
            throw new ApiException(ErrorCode.INVALID_INPUT, "옵션이 해당 상품에 속하지 않습니다. product id: " + productId);
        }

        optionRepository.delete(option);

        return null;
    }

    @Override
    @Transactional
    public ProductDto.Image createProductImage(Long productId, ProductCreateRequest.ProductImage request) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiException(ErrorCode.RESOURCE_NOT_FOUND, "product id: " + productId));

        ProductOptionEntity option = optionRepository.findById(request.getOptionId())
                .orElse(null);

        ProductImageEntity image = productMapper.toProductImageEntity(request, product, option);
        image.setProduct(product);
        image = imageRepository.save(image);

        return productMapper.toImage(image);
    }

    private void setRelatedProducts(ProductDto.Product productDetail) {
        List<Long> categoryIds = productDetail.getCategories().stream()
                .map(ProductDto.Category::getId)
                .toList();

        if (categoryIds.isEmpty()) return;

        ProductListRequest request = ProductListRequest.builder()
                .category(categoryIds)
                .page(1)
                .perPage(10)
                .sort("createdAt:desc")
                .build();

        ProductListResponse response = getProducts(request);
        List<ProductDto.ProductSummary> filteredProducts = response.getItems().stream()
                        .filter(it -> !Objects.equals(it.getId(), productDetail.getId()))
                        .toList();

        productDetail.setRelatedProducts(filteredProducts);
    }

    private static Specification<ProductEntity> getSpecification(ProductListRequest request) {
        Specification<ProductEntity> spec = (root, query, cb) -> cb.conjunction();

        // 상태 필터
        if (request.getStatus() != null) {
            spec = spec.and(ProductSpecification.withStatus(request.getStatus()));
        }

        // 가격 범위 필터
        if (request.getMinPrice() != null) {
            spec = spec.and(ProductSpecification.withMinPrice(BigDecimal.valueOf(request.getMinPrice())));
        }

        if (request.getMaxPrice() != null) {
            spec = spec.and(ProductSpecification.withMaxPrice(BigDecimal.valueOf(request.getMaxPrice())));
        }

        // 카테고리 필터
        if (request.getCategory() != null && !request.getCategory().isEmpty()) {
            spec = spec.and(ProductSpecification.withCategoryId(request.getCategory()));
        }

        // 판매자 필터
        if (request.getSeller() != null) {
            spec = spec.and(ProductSpecification.withSellerId(request.getSeller()));
        }

        // 브랜드 필터
        if (request.getBrand() != null) {
            spec = spec.and(ProductSpecification.withBrandId(request.getBrand()));
        }

        // 태그 필터
        if (request.getTag() != null && !request.getTag().isEmpty()) {
            spec = spec.and(ProductSpecification.withTagIds(request.getTag()));
        }

        // 재고 여부 필터
        if (request.getInStock() != null) {
            spec = spec.and(ProductSpecification.inStock(request.getInStock()));
        }

        // 검색어 필터
        if (request.getSearch() != null && !request.getSearch().isEmpty()) {
            spec = spec.and(ProductSpecification.withSearch(request.getSearch()));
        }

        // 등록일 범위 필터
        if (request.getCreatedFrom() != null) {
            LocalDateTime fromDate = request.getCreatedFrom().atStartOfDay();
            spec = spec.and(ProductSpecification.withCreatedDateAfter(fromDate));
        }

        if (request.getCreatedTo() != null) {
            // 날짜의 끝(23:59:59)으로 설정
            LocalDateTime toDate = request.getCreatedTo().plusDays(1).atStartOfDay().minusSeconds(1);
            spec = spec.and(ProductSpecification.withCreatedDateBefore(toDate));
        }
        return spec;
    }

}
