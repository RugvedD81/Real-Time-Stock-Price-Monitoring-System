package com.example.Consumer_Service.repository;

import com.example.Consumer_Service.model.StockPrice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockPriceRepository extends JpaRepository<StockPrice,Long> {
}
