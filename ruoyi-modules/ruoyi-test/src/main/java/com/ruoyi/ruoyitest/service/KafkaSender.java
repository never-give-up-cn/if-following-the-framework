package com.ruoyi.ruoyitest.service;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

//创建 Kafka 生产者
//创建一个简单的生产者类，用于发送消息到 Kafka。
@Service
public class KafkaSender {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    /**
     *
     * 在发送消息时，
     * 可以通过设置消息的键（key）来指定消息应该被发送到哪个分区。
     * Kafka 使用消息键来决定消息应该被发送到哪个分区。
     * 如果没有显式设置键，则消息将被发送到随机选择的分区。
     * @param topic
     * @param message
     */
    public void sendMsg(String topic, String message) {
//        kafkaTemplate.send(topic, message);
        kafkaTemplate.send(new ProducerRecord<>("your-topic", "1", message));
    }
}
