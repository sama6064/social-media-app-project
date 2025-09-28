package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.NotificationResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Notification;
import com.project.social_media_app.repository.NotificationRepository;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.NotificationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Override
    public List<NotificationResponse> getUnreadNotificationsByUserId(Long userId) {
        List<Notification> notifications = notificationRepository.findAllByRecipientIdAndReadFalse(userId);
        return notificationMapper.toResponses(notifications);
    }

    @Override
    public List<NotificationResponse> getAllNotifications(Long userId) {
        List<Notification> notifications = notificationRepository.findAllByRecipientId(userId);
        return notificationMapper.toResponses(notifications);
    }

    @Override
    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOTIFICATION_NOT_FOUND));
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    @Override
    public void createNotification(NotificationRequest request) {
        Notification notification = notificationMapper.toEntity(request);
        notificationRepository.save(notification);
    }
}

