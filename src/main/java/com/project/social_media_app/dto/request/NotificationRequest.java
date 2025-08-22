package com.project.social_media_app.dto.request;

import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.common.NotificationType;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class NotificationRequest {
    private User recipient;
    private User sender;
    private NotificationType type; // FOLLOW, LIKE, COMMENT
    private String message;
    private boolean read = false;
    private Post post;
}
