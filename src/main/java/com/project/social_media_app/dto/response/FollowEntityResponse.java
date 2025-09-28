package com.project.social_media_app.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class FollowEntityResponse {
    private Long userId;
    private String username;
    private String fullName;
    private UserImageDetailsResponse profileImage;
}
