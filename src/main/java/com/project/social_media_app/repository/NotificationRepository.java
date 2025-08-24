package com.project.social_media_app.repository;

import com.project.social_media_app.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findAllByRecipientIdAndReadFalseOrderByCreatedAtDesc(Long recipientId);

    List<Notification> findAllByRecipientIdOrderByCreatedAtDesc(Long recipientId);
}
