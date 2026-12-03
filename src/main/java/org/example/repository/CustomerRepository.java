package org.example.repository;

import org.example.dto.CustomerOverviewDTO;
import org.example.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            SELECT new org.example.dto.CustomerOverviewDTO(
                c.id,
                COALESCE(c.name, ''),
                COALESCE(c.phone, ''),
                COALESCE(c.email, ''),
                CAST(COUNT(DISTINCT o.id) AS int),
                CAST(COALESCE(SUM(o.total), 0) AS int),
                MAX(o.orderDate)
            )
            FROM Customer c
            LEFT JOIN Order o ON c.id = o.customerId
            GROUP BY c.id, c.name, c.phone, c.email
            """)
    List<CustomerOverviewDTO> customerOverview();
}