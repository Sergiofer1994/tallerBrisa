package com.trivium.tallerbrisa.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ResendClientConfig {
    @Bean
    RestClient.Builder resendRestClientBuilder() {
        return RestClient.builder();
    }
}
