package org.example.dto;

import java.math.BigDecimal;

public record PaymentSummaryDto(
        String paymentMethod,
        long transactionCount,
        BigDecimal totalAmount
) {}
