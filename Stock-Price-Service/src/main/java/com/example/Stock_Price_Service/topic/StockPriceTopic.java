package com.example.Stock_Price_Service.topic;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class StockPriceTopic {

    @Bean
    public NewTopic topic(){
        return TopicBuilder.name("stock-topic").build();
    }
}
