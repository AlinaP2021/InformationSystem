package org.example.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.entity.User;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final RabbitTemplate rabbitTemplate;
    private final AuthorizationService authorizationService;

    public void createAndSendNotification(NotificationType notificationType) {
        final User currentUser = authorizationService.getAuthUser();
        final Notification notification = new Notification();
        notification.setNotificationType(notificationType);
        notification.setRecipients(Set.of(currentUser.getEmail()));
        rabbitTemplate.convertAndSend("notification_exchange", "notification_key", notification);
    }

    @Getter
    @Setter
    public static class Notification {
        private NotificationType notificationType;
        private Set<String> recipients;
    }

    public enum NotificationType {
        NEW_ORGANIZATION
    }

}
