package com.project.social_media_app.dto.response;

import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.common.NotificationType;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class NotificationResponse {
    private Long id;
    private Long recipientId;
    private Long senderId;
    private NotificationType type; // FOLLOW, LIKE, COMMENT
    private String message;
    private boolean read = false;
    private Long postId;
}
