package org.example.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class Notification {
    private NotificationType notificationType;
    private Set<String> recipients;
}
