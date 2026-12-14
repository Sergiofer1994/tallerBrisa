package com.trivium.tallerbrisa.mail;

import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.web.util.HtmlUtils;

import com.trivium.tallerbrisa.order.OrderLine;

final class EmailFormat {
    private static final Locale SPANISH = Locale.forLanguageTag("es-ES");
    private static final long CENTS_PER_EURO = 100;

    private EmailFormat() {
    }

    static String euros(long cents) {
        return NumberFormat.getCurrencyInstance(SPANISH).format((double) cents / CENTS_PER_EURO);
    }

    static String shippingLabel(long shippingCents) {
        return shippingCents == 0 ? "Gratis" : euros(shippingCents);
    }

    static String escape(String value) {
        return HtmlUtils.htmlEscape(value, StandardCharsets.UTF_8.name());
    }

    static String htmlRows(List<OrderLine> lines) {
        return lines.stream().map(EmailFormat::htmlRow).collect(Collectors.joining());
    }

    static String textLines(List<OrderLine> lines) {
        return lines.stream().map(EmailFormat::textLine).collect(Collectors.joining("\n"));
    }

    private static String htmlRow(OrderLine line) {
        return """
                <tr><td style="padding:8px 0;border-bottom:1px solid #eee8df">%s × %d</td>\
                <td style="padding:8px 0;border-bottom:1px solid #eee8df;text-align:right">%s</td></tr>"""
                .formatted(escape(line.productName()), line.quantity(), euros(line.totalCents()));
    }

    private static String textLine(OrderLine line) {
        return "- %s × %d: %s".formatted(line.productName(), line.quantity(), euros(line.totalCents()));
    }
}
