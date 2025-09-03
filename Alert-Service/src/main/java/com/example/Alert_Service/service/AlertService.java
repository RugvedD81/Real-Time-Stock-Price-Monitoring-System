package com.example.Alert_Service.service;

import com.example.Alert_Service.model.Alert;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlertService {

     private final ObjectMapper mapper=new ObjectMapper();

     private final List<Alert> alerts=new ArrayList<>();


     @KafkaListener(topics = "stock-topic",groupId = "alert-service")
     public void consume(String message) throws Exception{
        var node= mapper.readTree(message);
        String symbol=node.get("symbol").asText();
        double price=node.get("price").asDouble();


        if(price>500){
            Alert alert=new Alert(symbol,price,"High priced alerted");
            alerts.add(alert);
            System.out.println("Alert Triggered: "+alert);
        }
     }

     public List<Alert> getAlerts(){
         return alerts;
    }
}
