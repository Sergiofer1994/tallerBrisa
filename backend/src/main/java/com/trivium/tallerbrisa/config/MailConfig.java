package com.trivium.tallerbrisa.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.trivium.tallerbrisa.mail.BrevoEmailGateway;
import com.trivium.tallerbrisa.mail.EmailGateway;
import com.trivium.tallerbrisa.mail.LoggingEmailGateway;
import com.trivium.tallerbrisa.mail.MailProperties;

@Configuration
@EnableConfigurationProperties(MailProperties.class)
public class MailConfig {
    private static final String API_KEY_HEADER = "api-key";

    @Bean
    public EmailGateway emailGateway(MailProperties properties) {
        if (!properties.hasApiKey()) {
            return new LoggingEmailGateway();
        }
        RestClient restClient = RestClient.builder()
                .baseUrl(properties.apiUrl())
                .defaultHeader(API_KEY_HEADER, properties.apiKey())
                .build();
        return new BrevoEmailGateway(restClient, properties);
    }
}
