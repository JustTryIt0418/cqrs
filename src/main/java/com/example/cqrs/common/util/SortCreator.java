package com.example.cqrs.common.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Sort;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SortCreator {

    public static Sort createBasicSortBySortParams(String sort) {
        String[] sortParams = sort.split(":");
        String sortField = CaseConverter.convertToCamelCase(sortParams[0]); // snake_case -> camelCase 변환
        Sort.Direction direction = sortParams.length > 1 && sortParams[1].equalsIgnoreCase("asc")
                ? Sort.Direction.ASC : Sort.Direction.DESC;

        return Sort.by(direction, sortField);
    }
}
