package com.example.Stock_Price_Service.service;

import com.example.Stock_Price_Service.model.StockPrice;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

@Service
public class StockProducer {

    private final KafkaTemplate<String,String> kafkaTemplate;

    private final ObjectMapper mapper=new ObjectMapper();

    public StockProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendStockPrice(StockPrice stockPrice)throws JsonProcessingException{
        String message=mapper.writeValueAsString(stockPrice);
        kafkaTemplate.send("stock-topic",stockPrice.getSymbol(),message);
        System.out.println("message: "+message);
    }

}
