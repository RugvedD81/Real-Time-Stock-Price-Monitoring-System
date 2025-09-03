package com.example.Stock_Price_Service.controller;

import com.example.Stock_Price_Service.model.StockPrice;
import com.example.Stock_Price_Service.service.StockProducer;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stocks")
public class StockPriceController {

    private final StockProducer stockProducer;

    public StockPriceController(StockProducer stockProducer) {
        this.stockProducer = stockProducer;
    }


    @PostMapping
    public ResponseEntity<String> publishStock(@RequestBody StockPrice stockPrice)throws JsonProcessingException {
        stockProducer.sendStockPrice(stockPrice);
        return ResponseEntity.ok("Stock price published successfully!!");
    }
}
