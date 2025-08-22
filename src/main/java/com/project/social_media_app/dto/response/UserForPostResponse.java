package com.project.social_media_app.dto.response;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserForPostResponse {
    private Long userId;
    private String fullName;
}
