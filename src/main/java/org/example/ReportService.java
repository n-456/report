package org.example;

import org.example.dto.*;
import org.example.repository.CustomerRepository;
import org.example.repository.OrderRepository;
import org.example.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public ReportService(OrderRepository orderRepository, ProductRepository productRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    public List<OrderStatusReportDto> getOrderStatusReport() {
        return orderRepository.orderStatusReport();
    }

    public SaleOverviewDto getSaleOverview(LocalDate startDate, LocalDate endDate) {
        List<SaleOverviewDto> rows = orderRepository.saleOverview(startDate, endDate);
        if (rows == null || rows.isEmpty() || rows.get(0) == null) {
            return new SaleOverviewDto(BigDecimal.ZERO, 0L, BigDecimal.ZERO, 0L);
        }

        SaleOverviewDto current = rows.get(0);
        BigDecimal totalRevenue = current.totalRevenue() == null ? BigDecimal.ZERO : current.totalRevenue();
        long totalOrders = current.totalOrders();
        long totalProductsSold = current.totalProductsSold();

        BigDecimal avgOrderValue = totalOrders == 0
                ? BigDecimal.ZERO
                : totalRevenue.divide(BigDecimal.valueOf(totalOrders), 2, RoundingMode.HALF_UP);

        return new SaleOverviewDto(totalRevenue, totalOrders, avgOrderValue, totalProductsSold);
    }

    public List<SaleByDateDto> getSaleByDate(LocalDate startDate, LocalDate endDate) {
        return orderRepository.saleByDate(startDate, endDate);
    }

    public List<PaymentSummaryDto> getPaymentSummary() {
        return orderRepository.paymentSummary();
    }

    public List<StockReportDto> getStockReport() {
        return productRepository.stockReport();
    }

    public List<BestSellingDto> getBestSelling() {
        return productRepository.bestSelling();
    }

    public List<CustomerOverviewDTO> getCustomerOverview() {
        return customerRepository.customerOverview();
    }
}