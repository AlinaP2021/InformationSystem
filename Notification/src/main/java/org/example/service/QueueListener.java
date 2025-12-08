package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.Notification;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QueueListener {

    private final NotificationService notificationService;

    @RabbitListener(
            id = "notification_queue",
            bindings = @QueueBinding(
                    value = @Queue(value = "notification_queue", durable = "true"),
                    exchange = @Exchange(value = "notification_exchange"),
                    key = "notification_key"
            )
    )
    public void handleNotification(Notification notification) {
        notificationService.send(notification);
    }

}
