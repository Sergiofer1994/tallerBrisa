package com.trivium.tallerbrisa.mail;

import static org.assertj.core.api.Assertions.assertThat;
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
class OrderConfirmationSenderTest {
    @Mock
    private EmailGateway gateway;

    @Captor
    private ArgumentCaptor<EmailMessage> messageCaptor;

    @Test
    void sendsConfirmationToCustomer() {
        OrderConfirmationSender sender = new OrderConfirmationSender(gateway, new OrderEmailTemplate());

        sender.send(summary());

        verify(gateway).send(messageCaptor.capture());
        EmailMessage message = messageCaptor.getValue();
        assertThat(message.recipient()).isEqualTo(new EmailContact("marta@example.com", "Marta"));
        assertThat(message.replyTo()).isNull();
        assertThat(message.subject()).isEqualTo("Taller Brisa · Pedido TB-1234ABCD confirmado");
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
