package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.NotificationResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Notification;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.common.NotificationType;
import com.project.social_media_app.repository.NotificationRepository;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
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
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Override
    public List<NotificationResponse> getUnreadNotificationsByUserId(Long userId) {
        List<Notification> notifications = notificationRepository.findAllByRecipientIdAndReadFalseOrderByCreatedAtDesc(userId);
        return notificationMapper.toResponses(notifications);
    }

    @Override
    public List<NotificationResponse> getAllNotifications(Long userId) {
        List<Notification> notifications = notificationRepository.findAllByRecipientIdOrderByCreatedAtDesc(userId);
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

    @Override
    public void likeNotificationRequest(Long userId, Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        String message = user.getFullName() + " Likes Your post " + post.getContent();
        NotificationRequest notificationRequest = NotificationRequest.builder()
                .type(NotificationType.LIKE)
                .post(post)
                .recipient(post.getUser())
                .sender(user)
                .message(message)
                .build();
        this.createNotification(notificationRequest);
    }

    @Override
    public void commentNotificationRequest(Long userId, Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        if (!post.getUser().getId().equals(userId)) {
            String message = user.getFullName() + " commented on your post: " + post.getContent();
            NotificationRequest notificationRequest = NotificationRequest.builder()
                    .recipient(post.getUser())
                    .sender(user)
                    .type(NotificationType.COMMENT)
                    .message(message)
                    .post(post)
                    .build();
            this.createNotification(notificationRequest);
        }
    }

    @Override
    public void FollowNotificationRequest(User myUser, User targetUser) {
            String message = myUser.getFullName() + " Followed You ";
            NotificationRequest notificationRequest = NotificationRequest.builder()
                    .recipient(targetUser)
                    .sender(myUser)
                    .type(NotificationType.FOLLOW)
                    .message(message)
                    .build();
            this.createNotification(notificationRequest);
    }
}

