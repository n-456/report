package org.example.dto;

import java.math.BigDecimal;

public record BestSellingDto(
        long productId,
        String productName,
        String category,
        long totalQuantitySold,
        BigDecimal totalRevenue
) {}
