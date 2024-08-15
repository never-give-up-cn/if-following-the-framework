package com.ruoyi.ruoyimq.controller;

import com.ruoyi.ruoyimq.component.RabbitConsumer;
import com.ruoyi.ruoyimq.component.RabbitProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rabbitmq")
public class TestController {
    private static final Logger log = LoggerFactory.getLogger(RabbitConsumer.class);
    private final RabbitProducer rabbitProducer;

    @Autowired
    public TestController(RabbitProducer rabbitProducer) {
        this.rabbitProducer = rabbitProducer;
    }

    @GetMapping("/send")
    public String sendMessage(@RequestParam Integer message) {
        long startTime = System.nanoTime();
        for (int i = 0; i < message; i++) {
            rabbitProducer.send(String.valueOf(i));
        }
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println("Execution time: " + duration / 1_000_000_000.0 / 60 + " 分");
        log.debug("Execution time: " + duration / 1_000_000_000.0 / 60 + " 分");
        return "Execution time: " + duration / 1_000_000_000.0 / 60 + " 分";
    }

}
