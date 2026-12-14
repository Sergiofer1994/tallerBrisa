package com.trivium.tallerbrisa.mail;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.trivium.tallerbrisa.order.OrderLine;
import com.trivium.tallerbrisa.order.OrderSummary;

@ExtendWith(MockitoExtension.class)
class OrderNotificationSenderTest {
    @Mock
    private EmailGateway gateway;

    @Captor
    private ArgumentCaptor<EmailMessage> messageCaptor;

    @Test
    void sendsNotificationToShopWithCustomerAsReplyTo() {
        OrderNotificationSender sender = senderNotifying("hola@tresdevs.com");

        sender.send(summary());

        verify(gateway).send(messageCaptor.capture());
        EmailMessage message = messageCaptor.getValue();
        assertThat(message.recipient()).isEqualTo(new EmailContact("hola@tresdevs.com", "Taller Brisa"));
        assertThat(message.replyTo()).isEqualTo(new EmailContact("marta@example.com", "Marta"));
        assertThat(message.subject()).startsWith("Nuevo pedido TB-1234ABCD");
    }

    @Test
    void skipsNotificationWhenNoAddressIsConfigured() {
        OrderNotificationSender sender = senderNotifying(" ");

        sender.send(summary());

        verify(gateway, never()).send(any());
    }

    private OrderNotificationSender senderNotifying(String notificationEmail) {
        MailProperties properties = new MailProperties(
                "", "https://api.brevo.test", "hola@tresdevs.com", "Taller Brisa", notificationEmail);
        return new OrderNotificationSender(gateway, new OrderNotificationTemplate(), properties);
    }

    private OrderSummary summary() {
        return new OrderSummary(
                "TB-1234ABCD",
                "Marta",
                "marta@example.com",
                List.of(new OrderLine("Taza Duna", 1, 1800)),
                1800,
                490);
    }
}
