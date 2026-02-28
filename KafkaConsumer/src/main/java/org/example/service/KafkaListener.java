package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KafkaListener {

    @org.springframework.kafka.annotation.KafkaListener(topics = "mainTopic", groupId = "mainGroup")
    public void listen(String message) {
        log.info("Receiving: {}", message);
    }
}
