package org.example.repository;

import org.example.dto.OrderStatusReportDto;
import org.example.dto.PaymentSummaryDto;
import org.example.dto.SaleByDateDto;
import org.example.dto.SaleOverviewDto;
import org.example.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // 1. Báo cáo trạng thái đơn hàng
    @Query("""
            SELECT new org.example.dto.OrderStatusReportDto(
                COALESCE(o.status, 'none'),
                COUNT(o.id),
                CAST(COALESCE(SUM(o.total), 0) AS BigDecimal)
            )
            FROM Order o
            GROUP BY o.status
            """)
    List<OrderStatusReportDto> orderStatusReport();

    // 2. Tổng quan doanh số theo khoảng thời gian
    @Query("""
            SELECT new org.example.dto.SaleOverviewDto(
                CAST(COALESCE(SUM(o.total), 0) AS BigDecimal),
                COUNT(DISTINCT o.id),
                CAST(0 AS BigDecimal),
                COALESCE(SUM(od.quantity), 0)
            )
            FROM Order o
            LEFT JOIN OrderDetail od ON od.orderId = o.id
            WHERE o.status = 'done'
              AND o.orderDate BETWEEN :startDate AND :endDate
            """)
    List<SaleOverviewDto> saleOverview(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    // 3. Doanh số theo từng ngày
    @Query("""
            SELECT new org.example.dto.SaleByDateDto(
                o.orderDate,
                CAST(COALESCE(SUM(o.total), 0) AS BigDecimal),
                COUNT(DISTINCT o.id),
                COALESCE(SUM(od.quantity), 0)
            )
            FROM Order o
            LEFT JOIN OrderDetail od ON od.orderId = o.id
            WHERE o.status = 'done'
              AND o.orderDate BETWEEN :startDate AND :endDate
            GROUP BY o.orderDate
            ORDER BY o.orderDate ASC
            """)
    List<SaleByDateDto> saleByDate(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    // 4. Tổng hợp theo phương thức thanh toán
    @Query("""
            SELECT new org.example.dto.PaymentSummaryDto(
                COALESCE(o.paymentMethod, 'none'),
                COUNT(o.id),
                CAST(COALESCE(SUM(o.total), 0) AS BigDecimal)
            )
            FROM Order o
            GROUP BY o.paymentMethod
            """)
    List<PaymentSummaryDto> paymentSummary();
}