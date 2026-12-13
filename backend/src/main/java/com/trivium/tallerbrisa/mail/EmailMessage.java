package com.trivium.tallerbrisa.mail;

public record EmailMessage(
        EmailContact recipient,
        EmailContact replyTo,
        String subject,
        String htmlContent,
        String textContent) {

    public static EmailMessage to(EmailContact recipient, OrderEmail content) {
        return new EmailMessage(recipient, null, content.subject(), content.htmlContent(), content.textContent());
    }

    public EmailMessage withReplyTo(EmailContact contact) {
        return new EmailMessage(recipient, contact, subject, htmlContent, textContent);
    }
}
