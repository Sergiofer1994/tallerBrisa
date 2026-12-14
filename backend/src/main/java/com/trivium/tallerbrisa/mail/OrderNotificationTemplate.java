package com.trivium.tallerbrisa.mail;

import static com.trivium.tallerbrisa.mail.EmailFormat.escape;
import static com.trivium.tallerbrisa.mail.EmailFormat.euros;
import static com.trivium.tallerbrisa.mail.EmailFormat.htmlRows;
import static com.trivium.tallerbrisa.mail.EmailFormat.shippingLabel;
import static com.trivium.tallerbrisa.mail.EmailFormat.textLines;

import org.springframework.stereotype.Component;

import com.trivium.tallerbrisa.order.OrderSummary;

@Component
public class OrderNotificationTemplate {

    public OrderEmail render(OrderSummary summary) {
        return new OrderEmail(subject(summary), html(summary), text(summary));
    }

    private String subject(OrderSummary summary) {
        return "Nuevo pedido " + summary.reference() + " · " + euros(summary.totalCents());
    }

    private String html(OrderSummary summary) {
        return """
                <div style="font-family:Arial,sans-serif;color:#302b26;max-width:560px;margin:0 auto">
                  <h1 style="color:#73566c;font-size:22px">Nuevo pedido %s</h1>
                  <p><strong>Cliente:</strong> %s<br><strong>Email:</strong> <a href="mailto:%s">%s</a></p>
                  <table style="width:100%%;border-collapse:collapse">%s</table>
                  <p style="margin-top:16px">Subtotal: %s<br>Envío: %s<br><strong>Total: %s</strong></p>
                  <p style="color:#726a62;font-size:13px">Responde a este correo para escribir directamente al cliente.</p>
                </div>
                """.formatted(
                escape(summary.reference()),
                escape(summary.customerName()),
                escape(summary.customerEmail()),
                escape(summary.customerEmail()),
                htmlRows(summary.lines()),
                euros(summary.subtotalCents()),
                shippingLabel(summary.shippingCents()),
                euros(summary.totalCents()));
    }

    private String text(OrderSummary summary) {
        return """
                Nuevo pedido %s

                Cliente: %s
                Email: %s

                %s

                Subtotal: %s
                Envío: %s
                Total: %s

                Responde a este correo para escribir directamente al cliente.
                """.formatted(
                summary.reference(),
                summary.customerName(),
                summary.customerEmail(),
                textLines(summary.lines()),
                euros(summary.subtotalCents()),
                shippingLabel(summary.shippingCents()),
                euros(summary.totalCents()));
    }
}
