package com.ruoyi.ruoyimq.component;
import com.ruoyi.common.core.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
//?创建一个简单的生产者类，用于向 RabbitMQ 发送消息：
@Component
public class RabbitProducer {
    private static final Logger log = LoggerFactory.getLogger(RabbitConsumer.class);

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public RabbitProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(String message) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, "example.routing.key", message);
        System.out.println("Sent message: " + message);
        log.info("Sent message: " + message);
    }
}
