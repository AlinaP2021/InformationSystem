package org.example.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NotificationType {

    NEW_ORGANIZATION("notification.header.new.organization", "notification.message.new.organization");

    private final String headerCode;
    private final String messageCode;
}
