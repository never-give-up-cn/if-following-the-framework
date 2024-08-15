package com.ruoyi.ruoyitest.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private final KafkaSender kafkaSender;
    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    public KafkaConsumer(KafkaSender kafkaSender) {
        this.kafkaSender = kafkaSender;
    }


    @KafkaListener(topics = "my-topic", groupId = "ruoyi-test")
    public void listen(@Payload String message,
                       @Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition,
                       @Header(KafkaHeaders.OFFSET) long offset) {
        try {
            // 处理消息
            process(message);
        } catch (Exception e) {
            // 错误处理逻辑
            handleException(e, message, partition, offset);
        }
    }

    private void process(String message) {
        int i = 1 / 1;
        System.out.println("Received message: " + message + "---" + i);
        log.info("Received message: " + message + "---" + i);

        // 实现消息处理逻辑
    }

    private void handleException(Exception e, String message, int partition, long offset) {
        // 记录错误日志
        System.err.println("Error processing message: " + message + " at partition " + partition + ", offset " + offset);
        log.info("Error processing message: " + message);
        e.printStackTrace();

        // 可以在这里实现重试逻辑
        retry(message, partition, offset);
    }

    private void retry(String message, int partition, long offset) {
        // 实现重试逻辑
        System.err.println("Retrying message: " + message + " at partition " + partition + ", offset " + offset);
        kafkaSender.sendMsg("my-topic", message);
        log.error("实现重试逻辑 Retrying message: " + message);
    }
}
