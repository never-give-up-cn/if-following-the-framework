package com.ruoyi.ruoyitest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

//创建 Kafka 生产者
//创建一个简单的生产者类，用于发送消息到 Kafka。
@Service
public class KafkaSender {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMsg(String topic, String message) {
        kafkaTemplate.send(topic, message);
    }
}
