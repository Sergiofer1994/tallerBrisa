package com.trivium.tallerbrisa.mail;

import static com.trivium.tallerbrisa.mail.EmailFormat.escape;
import static com.trivium.tallerbrisa.mail.EmailFormat.euros;
import static com.trivium.tallerbrisa.mail.EmailFormat.htmlRows;
import static com.trivium.tallerbrisa.mail.EmailFormat.shippingLabel;
import static com.trivium.tallerbrisa.mail.EmailFormat.textLines;

import org.springframework.stereotype.Component;

import com.trivium.tallerbrisa.order.OrderSummary;

@Component
public class OrderEmailTemplate {

    public OrderEmail render(OrderSummary summary) {
        return new OrderEmail(subject(summary), html(summary), text(summary));
    }

    private String subject(OrderSummary summary) {
        return "Taller Brisa · Pedido " + summary.reference() + " confirmado";
    }

    private String html(OrderSummary summary) {
        return """
                <div style="font-family:Arial,sans-serif;color:#302b26;max-width:560px;margin:0 auto">
                  <h1 style="color:#73566c;font-size:22px">¡Gracias por tu pedido, %s!</h1>
                  <p>Hemos recibido tu pedido <strong>%s</strong>.</p>
                  <table style="width:100%%;border-collapse:collapse">%s</table>
                  <p style="margin-top:16px">Subtotal: %s<br>Envío: %s<br><strong>Total: %s</strong></p>
                  <p style="color:#726a62;font-size:13px">Pedido de demostración del portfolio de tresdevs: no se ha realizado ningún cobro.</p>
                </div>
                """.formatted(
                escape(summary.customerName()),
                escape(summary.reference()),
                htmlRows(summary.lines()),
                euros(summary.subtotalCents()),
                shippingLabel(summary.shippingCents()),
                euros(summary.totalCents()));
    }

    private String text(OrderSummary summary) {
        return """
                ¡Gracias por tu pedido, %s!

                Pedido: %s
                %s

                Subtotal: %s
                Envío: %s
                Total: %s

                Pedido de demostración del portfolio de tresdevs: no se ha realizado ningún cobro.
                """.formatted(
                summary.customerName(),
                summary.reference(),
                textLines(summary.lines()),
                euros(summary.subtotalCents()),
                shippingLabel(summary.shippingCents()),
                euros(summary.totalCents()));
    }
}
