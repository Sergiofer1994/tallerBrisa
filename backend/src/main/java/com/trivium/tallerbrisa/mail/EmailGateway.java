package com.trivium.tallerbrisa.mail;

public interface EmailGateway {
    void send(EmailMessage message);
}
