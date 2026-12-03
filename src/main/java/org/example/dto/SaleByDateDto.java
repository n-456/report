package org.example.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SaleByDateDto(
        LocalDate saleDate,
        BigDecimal totalRevenue,
        long totalOrders,
        long totalProductsSold
) {}