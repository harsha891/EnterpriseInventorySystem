package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Stock;


public interface StockRepository extends JpaRepository<Stock, Long> {

    Optional<Stock> findBySku(String sku);

    @Modifying
    @Query("""
        UPDATE Stock s
        SET s.quantity = s.quantity - :qty
        WHERE s.sku = :sku AND s.quantity >= :qty
    """)
    int reserve(@Param("sku") String sku, @Param("qty") int qty);
}
