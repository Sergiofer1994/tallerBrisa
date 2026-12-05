package com.trivium.tallerbrisa.order;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

class ResendEmailServiceTest {
    @Test
    void sendsDemoInvoiceToResendWithoutExposingCardData() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        ResendEmailService service = new ResendEmailService(
                builder,
                "re_test_key",
                "Taller Brisa <facturas@example.com>",
                "https://api.resend.test"
        );
        OrderReceipt receipt = new OrderReceipt(
                "TB-12345678",
                "cliente@example.com",
                "card",
                List.of(new OrderReceipt.LineItem("<Taza & cuenco>", 1, 1800)),
                1800,
                490,
                2290
        );

        server.expect(requestTo("https://api.resend.test/emails"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(header(HttpHeaders.AUTHORIZATION, "Bearer re_test_key"))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("cliente@example.com")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("&lt;Taza &amp; cuenco&gt;")))
                .andRespond(withSuccess());

        service.send(receipt);

        server.verify();
    }

    @Test
    void refusesToSendWhenResendIsNotConfigured() {
        ResendEmailService service = new ResendEmailService(
                RestClient.builder(),
                "",
                "",
                "https://api.resend.test"
        );
        OrderReceipt receipt = new OrderReceipt(
                "TB-12345678",
                "cliente@example.com",
                "card",
                List.of(new OrderReceipt.LineItem("Taza Duna", 1, 1800)),
                1800,
                490,
                2290
        );

        assertThrows(ResponseStatusException.class, () -> service.send(receipt));
    }
}
