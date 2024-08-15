package com.ruoyi.ruoyitest.controller;

import com.ruoyi.ruoyitest.service.KafkaSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class TestController {

    private final KafkaSender kafkaSender;

    public TestController(KafkaSender kafkaSender) {
        this.kafkaSender = kafkaSender;
    }

    @GetMapping("/send")
    public String sendMessage(@RequestParam String message) {
        kafkaSender.sendMsg("my-topic", message);
        return "Message sent: " + message;
    }
}
