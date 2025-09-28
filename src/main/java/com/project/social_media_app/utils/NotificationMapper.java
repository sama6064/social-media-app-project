package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.NotificationResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Notification;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationMapper {
    private final UserRepository userRepository;

    public NotificationResponse toResponse(Notification notification) {

        NotificationResponse response = NotificationResponse.builder()
                .id(notification.getId())
                .recipientId(notification.getRecipient().getId())
                .senderId(notification.getSender().getId())
                .type(notification.getType())
                .message(notification.getMessage())
                .read(notification.isRead())
                .build();
        if (notification.getPost() != null) {
            response.setPostId(notification.getPost().getId());
        }
        return response;
    }

    public List<NotificationResponse> toResponses(List<Notification> notifications) {
        return notifications.stream()
                .map(this::toResponse)
                .toList();
    }

    public Notification toEntity(NotificationRequest request) {
        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .sender(request.getSender())
                .type(request.getType())
                .message(request.getMessage())
                .read(request.isRead())
                .build();
        if (request.getPost() != null) {
            notification.setPost(request.getPost());
        }
        return notification;
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
    }

}
