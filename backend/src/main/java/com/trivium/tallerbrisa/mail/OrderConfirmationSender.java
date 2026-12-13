package com.trivium.tallerbrisa.mail;

import org.springframework.stereotype.Component;

import com.trivium.tallerbrisa.order.OrderSummary;

@Component
public class OrderConfirmationSender {
    private final EmailGateway gateway;
    private final OrderEmailTemplate template;

    public OrderConfirmationSender(EmailGateway gateway, OrderEmailTemplate template) {
        this.gateway = gateway;
        this.template = template;
    }

    public void send(OrderSummary summary) {
        EmailContact customer = new EmailContact(summary.customerEmail(), summary.customerName());
        gateway.send(EmailMessage.to(customer, template.render(summary)));
    }
}
