package com.project.social_media_app.service;

import java.util.concurrent.CompletableFuture;

public interface EmailService {
    CompletableFuture<String> sendEmail(
            String to,
            String fullName,
            String activationCode);
}
