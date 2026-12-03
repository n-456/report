package org.example.dto;

public record StockReportDto (
    long productId,
    String productName,
    int productInStock
) {}
