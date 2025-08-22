package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.NotificationResponse;
import com.project.social_media_app.model.Notification;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.common.NotificationType;

import java.util.List;

public interface NotificationService {
    List<NotificationResponse> getUnreadNotificationsByUserId(Long userId);
    List<NotificationResponse> getAllNotifications(Long userId);
    void markAsRead(Long notificationId);
    void createNotification(NotificationRequest request);

    void likeNotificationRequest(Long userId, Long postId);

    void commentNotificationRequest(Long userId, Long postId);

    void FollowNotificationRequest(User myUser, User targetUser);
}
