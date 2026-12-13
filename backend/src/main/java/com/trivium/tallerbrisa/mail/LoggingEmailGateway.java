package com.trivium.tallerbrisa.mail;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingEmailGateway implements EmailGateway {
    private static final Logger log = LoggerFactory.getLogger(LoggingEmailGateway.class);

    @Override
    public void send(EmailMessage message) {
        log.info("Email (sin BREVO_API_KEY, no se envía) para {}:\n{}\n{}",
                message.recipient().email(), message.subject(), message.textContent());
    }
}
