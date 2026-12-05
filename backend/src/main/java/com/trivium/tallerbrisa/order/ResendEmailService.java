package com.trivium.tallerbrisa.order;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.HtmlUtils;

@Service
public class ResendEmailService {
    private final RestClient restClient;
    private final String apiKey;
    private final String from;

    public ResendEmailService(
            RestClient.Builder restClientBuilder,
            @Value("${resend.api-key:}") String apiKey,
            @Value("${resend.from:}") String from,
            @Value("${resend.api-url:https://api.resend.com}") String apiUrl
    ) {
        this.restClient = restClientBuilder.baseUrl(apiUrl).build();
        this.apiKey = apiKey;
        this.from = from;
    }

    public void send(OrderReceipt receipt) {
        if (apiKey.isBlank() || from.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "El envío de correo no está configurado. Configura RESEND_API_KEY y RESEND_FROM.");
        }

        Map<String, Object> message = Map.of(
                "from", from,
                "to", List.of(receipt.email()),
                "subject", "Pedido " + receipt.orderReference() + " | Taller Brisa",
                "html", buildHtml(receipt),
                "text", buildText(receipt)
        );

        try {
            restClient.post()
                    .uri("/emails")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(message)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                    "Resend no pudo aceptar el correo. El carrito sigue intacto; puedes intentarlo de nuevo.",
                    exception);
        }
    }

    private String buildHtml(OrderReceipt receipt) {
        String rows = receipt.items().stream()
                .map(item -> """
                        <tr>
                          <td style="padding:10px;border-bottom:1px solid #eee8df">%s × %d</td>
                          <td style="padding:10px;border-bottom:1px solid #eee8df;text-align:right">%s</td>
                        </tr>
                        """.formatted(
                        HtmlUtils.htmlEscape(item.productName()),
                        item.quantity(),
                        formatEuros(item.unitPriceCents() * item.quantity())
                ))
                .collect(Collectors.joining());
        String shipping = receipt.shippingCents() == 0 ? "Gratis" : formatEuros(receipt.shippingCents());

        return """
                <!doctype html>
                <html lang="es">
                  <body style="margin:0;padding:24px;background:#f8f5f0;color:#302b26;font-family:Arial,sans-serif">
                    <main style="max-width:620px;margin:0 auto;padding:28px;background:#fffdfa;border-radius:12px">
                      <p style="color:#806849;font-size:13px;letter-spacing:1px">TALLER BRISA</p>
                      <h1 style="color:#73566c;font-size:24px">Factura de demostración</h1>
                      <p style="padding:12px;background:#f5f0e8;border-radius:8px">
                        Documento informativo no válido como factura fiscal. El pago es una simulación y no se ha realizado ningún cobro.
                      </p>
                      <p><strong>Pedido:</strong> %s<br><strong>Fecha:</strong> %s<br><strong>Método:</strong> %s</p>
                      <table style="width:100%%;border-collapse:collapse">
                        <thead><tr><th style="padding:10px;text-align:left">Pieza</th><th style="padding:10px;text-align:right">Importe</th></tr></thead>
                        <tbody>%s</tbody>
                      </table>
                      <p style="text-align:right">Subtotal: %s<br>Envío: %s</p>
                      <p style="text-align:right;font-size:18px"><strong>Total: %s</strong></p>
                    </main>
                  </body>
                </html>
                """.formatted(
                HtmlUtils.htmlEscape(receipt.orderReference()),
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                paymentMethodLabel(receipt.paymentMethod()),
                rows,
                formatEuros(receipt.subtotalCents()),
                shipping,
                formatEuros(receipt.totalCents())
        );
    }

    private String buildText(OrderReceipt receipt) {
        String items = receipt.items().stream()
                .map(item -> "- %s × %d: %s".formatted(
                        item.productName(),
                        item.quantity(),
                        formatEuros(item.unitPriceCents() * item.quantity())
                ))
                .collect(Collectors.joining("\n"));
        String shipping = receipt.shippingCents() == 0 ? "Gratis" : formatEuros(receipt.shippingCents());

        return """
                Taller Brisa — Factura de demostración
                Documento informativo no válido como factura fiscal.
                Pago simulado: no se ha realizado ningún cobro.
                Pedido: %s
                Fecha: %s
                Método: %s

                %s

                Subtotal: %s
                Envío: %s
                Total: %s
                """.formatted(
                receipt.orderReference(),
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                paymentMethodLabel(receipt.paymentMethod()),
                items,
                formatEuros(receipt.subtotalCents()),
                shipping,
                formatEuros(receipt.totalCents())
        );
    }

    private String paymentMethodLabel(String paymentMethod) {
        return "google-pay".equals(paymentMethod) ? "Google Pay (simulado)" : "Tarjeta (simulada)";
    }

    private String formatEuros(long cents) {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-ES"));
        return format.format(BigDecimal.valueOf(cents, 2));
    }
}
