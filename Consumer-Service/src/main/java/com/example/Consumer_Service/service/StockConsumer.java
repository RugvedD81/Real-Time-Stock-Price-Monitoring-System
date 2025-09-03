package com.example.Consumer_Service.service;

import com.example.Consumer_Service.model.StockPrice;
import com.example.Consumer_Service.repository.StockPriceRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StockConsumer {

    private final StockPriceRepository stockPriceRepository;

    private final ObjectMapper mapper=new ObjectMapper();

    public StockConsumer(StockPriceRepository stockPriceRepository) {
        this.stockPriceRepository = stockPriceRepository;
    }

    @KafkaListener(topics = "stock-topic",groupId = "consumer-service")
    public void consume(String message) throws Exception{
        StockPrice stockPrice = mapper.readValue(message, StockPrice.class);
        stockPriceRepository.save(stockPrice);
        System.out.println("Saved to DB: "+stockPrice);
    }


}
