package com.example.Consumer_Service.controller;

import com.example.Consumer_Service.model.StockPrice;
import com.example.Consumer_Service.repository.StockPriceRepository;
import com.example.Consumer_Service.service.StockConsumer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockPriceController {

    private final StockPriceRepository stockPriceRepository;

    public StockPriceController(StockPriceRepository stockPriceRepository) {
        this.stockPriceRepository = stockPriceRepository;
    }

    @GetMapping
    public List<StockPrice> getAllStocks(){
        return stockPriceRepository.findAll();
    }

}
