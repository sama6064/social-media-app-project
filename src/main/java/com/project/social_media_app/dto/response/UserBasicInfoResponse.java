package com.project.social_media_app.dto.response;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserBasicInfoResponse {
    private Long userId;
    private String username;
    private String fullName;
    private UserImageDetailsResponse userProfileImage;
}
