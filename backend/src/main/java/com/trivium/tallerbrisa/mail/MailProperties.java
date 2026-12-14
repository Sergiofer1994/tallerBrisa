package com.trivium.tallerbrisa.mail;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mail")
public record MailProperties(
        String apiKey,
        String apiUrl,
        String senderEmail,
        String senderName,
        String notificationEmail) {

    public boolean hasApiKey() {
        return isPresent(apiKey);
    }

    public boolean hasNotificationEmail() {
        return isPresent(notificationEmail);
    }

    private static boolean isPresent(String value) {
        return value != null && !value.isBlank();
    }
}
