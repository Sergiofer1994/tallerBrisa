package com.trivium.tallerbrisa.mail;

import org.springframework.stereotype.Component;

import com.trivium.tallerbrisa.order.OrderSummary;

@Component
public class OrderNotificationSender {
    private final EmailGateway gateway;
    private final OrderNotificationTemplate template;
    private final MailProperties properties;

    public OrderNotificationSender(EmailGateway gateway, OrderNotificationTemplate template, MailProperties properties) {
        this.gateway = gateway;
        this.template = template;
        this.properties = properties;
    }

    public void send(OrderSummary summary) {
        if (!properties.hasNotificationEmail()) {
            return;
        }
        EmailContact shop = new EmailContact(properties.notificationEmail(), properties.senderName());
        EmailContact customer = new EmailContact(summary.customerEmail(), summary.customerName());
        gateway.send(EmailMessage.to(shop, template.render(summary)).withReplyTo(customer));
    }
}
