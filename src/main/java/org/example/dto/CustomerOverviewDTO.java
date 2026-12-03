package org.example.dto;

import java.time.LocalDate;

public record CustomerOverviewDTO (
    long customerId,
    String customerName,
    String customerPhone,
    String customerEmail,
    int totalOrders,
    int totalSpent,
    LocalDate latestOrderDate
){}
