package com.project.social_media_app.repository;

import com.project.social_media_app.model.Notification;
import com.project.social_media_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
    List<Notification> findAllByRecipientIdAndReadFalse(Long recipientId);
    List<Notification> findAllByRecipientId(Long recipientId);
}
