package com.ruoyi.ruoyitest.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "ruoyi-test")
    public void listen(String message) {
        System.out.println("Received message------------: " + message);
    }
}
