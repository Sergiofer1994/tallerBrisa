package com.trivium.tallerbrisa.mail;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withBadRequest;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class BrevoEmailGatewayTest {
    private static final String API_URL = "https://api.brevo.test";
    private static final String SEND_URL = API_URL + "/v3/smtp/email";

    private MockRestServiceServer server;
    private BrevoEmailGateway gateway;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder().baseUrl(API_URL).defaultHeader("api-key", "test-key");
        server = MockRestServiceServer.bindTo(builder).build();
        MailProperties properties = new MailProperties(
                "test-key", API_URL, "hola@tresdevs.com", "Taller Brisa", "hola@tresdevs.com");
        gateway = new BrevoEmailGateway(builder.build(), properties);
    }

    @Test
    void sendsEmailThroughBrevoWithoutReplyTo() {
        server.expect(requestTo(SEND_URL))
                .andExpect(method(HttpMethod.POST))
                .andExpect(header("api-key", "test-key"))
                .andExpect(jsonPath("$.sender.email").value("hola@tresdevs.com"))
                .andExpect(jsonPath("$.to[0].email").value("marta@example.com"))
                .andExpect(jsonPath("$.subject").value("Asunto"))
                .andExpect(jsonPath("$.replyTo").doesNotExist())
                .andRespond(withStatus(HttpStatus.CREATED));

        gateway.send(message());

        server.verify();
    }

    @Test
    void includesReplyToWhenPresent() {
        server.expect(requestTo(SEND_URL))
                .andExpect(jsonPath("$.replyTo.email").value("cliente@example.com"))
                .andRespond(withStatus(HttpStatus.CREATED));

        gateway.send(message().withReplyTo(new EmailContact("cliente@example.com", "Cliente")));

        server.verify();
    }

    @Test
    void wrapsBrevoErrors() {
        server.expect(requestTo(SEND_URL)).andRespond(withBadRequest());

        assertThatThrownBy(() -> gateway.send(message())).isInstanceOf(EmailDeliveryException.class);
    }

    private EmailMessage message() {
        return EmailMessage.to(
                new EmailContact("marta@example.com", "Marta"),
                new OrderEmail("Asunto", "<p>Hola</p>", "Hola"));
    }
}
