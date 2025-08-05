package com.example.cqrs.common.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CaseConverter {

    public static String convertToCamelCase(String snakeCase) {
        if (snakeCase.contains("_")) {
            StringBuilder result = new StringBuilder();
            boolean capitalize = false;

            for (char c : snakeCase.toCharArray()) {
                if (c == '_') {
                    capitalize = true;
                } else if (capitalize) {
                    result.append(Character.toUpperCase(c));
                    capitalize = false;
                } else {
                    result.append(c);
                }
            }

            return result.toString();
        }

        return snakeCase; // 이미 camelCase인 경우 그대로 반환
    }
}
