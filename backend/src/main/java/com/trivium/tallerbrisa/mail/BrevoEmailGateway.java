package com.trivium.tallerbrisa.mail;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.fasterxml.jackson.annotation.JsonInclude;

public class BrevoEmailGateway implements EmailGateway {
    private static final String SEND_EMAIL_PATH = "/v3/smtp/email";

    private final RestClient restClient;
    private final EmailContact sender;

    public BrevoEmailGateway(RestClient restClient, MailProperties properties) {
        this.restClient = restClient;
        this.sender = new EmailContact(properties.senderEmail(), properties.senderName());
    }

    @Override
    public void send(EmailMessage message) {
        BrevoEmailRequest request = new BrevoEmailRequest(
                sender,
                List.of(message.recipient()),
                message.replyTo(),
                message.subject(),
                message.htmlContent(),
                message.textContent());
        try {
            restClient.post()
                    .uri(SEND_EMAIL_PATH)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException exception) {
            throw new EmailDeliveryException("Brevo rechazó el envío del email", exception);
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record BrevoEmailRequest(
            EmailContact sender,
            List<EmailContact> to,
            EmailContact replyTo,
            String subject,
            String htmlContent,
            String textContent) {
    }
}
