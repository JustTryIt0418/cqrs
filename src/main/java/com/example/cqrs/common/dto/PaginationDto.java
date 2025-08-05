package com.example.cqrs.common.dto;

import com.example.cqrs.common.util.SortCreator;
import io.micrometer.common.util.StringUtils;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PaginationDto {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class PaginationInfo {
        private Long totalItems;
        private Integer totalPages;
        private Integer currentPage;
        private Integer perPage;
    }

    public static Pageable toPageable(int page, int size, String sort) {
        if (StringUtils.isBlank(sort)) {
            sort = "created_at:desc";
        }

        return PageRequest.of(
                page - 1,
                size,
                SortCreator.createBasicSortBySortParams(sort)
        );
    }
}
