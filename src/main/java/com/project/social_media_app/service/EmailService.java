package com.project.social_media_app.service;

import jakarta.mail.MessagingException;

public interface EmailService {
     void sendEmail(
            String to,
            String fullName,
            String activationCode
    ) throws MessagingException;
}
