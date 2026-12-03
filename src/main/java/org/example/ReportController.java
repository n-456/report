package org.example;

import org.example.dto.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/order-status")
    public ResponseEntity<List<OrderStatusReportDto>> getOrderStatusReport() {
        return ResponseEntity.ok(reportService.getOrderStatusReport());
    }

    @GetMapping("/sale-overview")
    public ResponseEntity<SaleOverviewDto> getSaleOverview(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return ResponseEntity.ok(reportService.getSaleOverview(startDate, endDate));
    }

    @GetMapping("/sale-by-date")
    public ResponseEntity<List<SaleByDateDto>> getSaleByDate(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return ResponseEntity.ok(reportService.getSaleByDate(startDate, endDate));
    }

    @GetMapping("/payment-summary")
    public ResponseEntity<List<PaymentSummaryDto>> getPaymentSummary() {
        return ResponseEntity.ok(reportService.getPaymentSummary());
    }

    @GetMapping("/stock")
    public ResponseEntity<List<StockReportDto>> getStockReport() {
        return ResponseEntity.ok(reportService.getStockReport());
    }

    @GetMapping("/best-selling")
    public ResponseEntity<List<BestSellingDto>> getBestSelling() {
        return ResponseEntity.ok(reportService.getBestSelling());
    }

    @GetMapping("/customer-overview")
    public ResponseEntity<List<CustomerOverviewDTO>> getCustomerOverview(){
        return ResponseEntity.ok(reportService.getCustomerOverview());
    }
}