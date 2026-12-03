package org.example.dto;

import java.math.BigDecimal;

public record OrderStatusReportDto(
        String orderStatus,
        long orderCount,
        BigDecimal totalOrderValue
) {}