package org.example.repository;

import org.example.dto.BestSellingDto;
import org.example.dto.StockReportDto;
import org.example.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // 1. Báo cáo tồn kho
    @Query("""
            SELECT new org.example.dto.StockReportDto(
                COALESCE(p.id, 0),
                COALESCE(p.name, ''),
                COALESCE(p.stock, 0)
            )
            FROM Product p
            """)
    List<StockReportDto> stockReport();

    // 2. Sản phẩm bán chạy
    @Query("""
            SELECT new org.example.dto.BestSellingDto(
                COALESCE(p.id, 0),
                COALESCE(p.name, ''),
                COALESCE(p.category, ''),
                COALESCE(SUM(od.quantity), 0),
                CAST(COALESCE(SUM(od.quantity) * p.unitPrice, 0) AS BigDecimal)
            )
            FROM Product p
            LEFT JOIN OrderDetail od ON od.productId = p.id
            GROUP BY p.id, p.name, p.category, p.unitPrice
            ORDER BY COALESCE(SUM(od.quantity), 0) DESC
            """)
    List<BestSellingDto> bestSelling();
}