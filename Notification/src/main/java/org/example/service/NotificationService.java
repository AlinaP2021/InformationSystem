package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.Notification;
import org.springframework.boot.autoconfigure.mail.MailProperties;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final MailProperties mailProperties;
    private final JavaMailSender javaMailSender;
    private final MessageSource messageSource;

    public void send(Notification notification) {
        final SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setSubject(getTitle(notification));
        simpleMailMessage.setText(getMessage(notification));
        simpleMailMessage.setFrom(mailProperties.getUsername());
        notification.getRecipients().forEach(email -> {
            simpleMailMessage.setTo(email);
            javaMailSender.send(simpleMailMessage);
        });
    }

    public String getMessage(Notification notification) {
        return messageSource.getMessage(notification.getNotificationType().getMessageCode(), null, LocaleContextHolder.getLocale());
    }

    public String getTitle(Notification notification) {
        return messageSource.getMessage(notification.getNotificationType().getHeaderCode(), null, LocaleContextHolder.getLocale());
    }
}
