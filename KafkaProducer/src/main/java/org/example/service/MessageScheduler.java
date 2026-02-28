package org.example.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageScheduler {

    private final KafkaSender kafkaSender;

    /**
     * Создание сообщения и отправка его в очередь каждые 5 секунд
     */
    @Scheduled(fixedRate = 5000)
    public void generateAndSendMessage() {
        final String message = "Message-" + (int) (Math.random() * 101);
        kafkaSender.sendMessage(message, "mainTopic");
    }
}
