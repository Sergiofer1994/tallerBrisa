package com.trivium.tallerbrisa.mail;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.trivium.tallerbrisa.order.OrderLine;
import com.trivium.tallerbrisa.order.OrderSummary;

class OrderNotificationTemplateTest {
    private final OrderNotificationTemplate template = new OrderNotificationTemplate();

    @Test
    void subjectIncludesReferenceAndTotal() {
        assertThat(template.render(summary("Marta")).subject())
                .containsPattern("Nuevo pedido TB-1234ABCD · 116,90\\h€");
    }

    @Test
    void showsCustomerContactAndLines() {
        OrderEmail email = template.render(summary("Marta"));

        assertThat(email.textContent())
                .contains("Cliente: Marta")
                .contains("Email: marta@example.com")
                .contains("Jarrón Ola × 2");
        assertThat(email.htmlContent()).contains("mailto:marta@example.com").contains("Jarrón Ola × 2");
    }

    @Test
    void htmlEscapesCustomerName() {
        OrderEmail email = template.render(summary("<b>Marta</b>"));

        assertThat(email.htmlContent()).contains("&lt;b&gt;Marta&lt;/b&gt;").doesNotContain("<b>Marta</b>");
    }

    private OrderSummary summary(String customerName) {
        return new OrderSummary(
                "TB-1234ABCD",
                customerName,
                "marta@example.com",
                List.of(new OrderLine("Jarrón Ola", 2, 5600)),
                11200,
                490);
    }
}
