package org.example.dto;

import java.math.BigDecimal;

public record SaleOverviewDto(
        BigDecimal totalRevenue,
        long totalOrders,
        BigDecimal averageOrderValue,
        long totalProductsSold
) {}