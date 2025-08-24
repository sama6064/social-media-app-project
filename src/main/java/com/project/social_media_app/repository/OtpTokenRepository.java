package com.project.social_media_app.repository;

import com.project.social_media_app.model.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {
    Optional<OtpToken> findByToken(String token);

    Optional<OtpToken> findByUserId(Long userId);
}
