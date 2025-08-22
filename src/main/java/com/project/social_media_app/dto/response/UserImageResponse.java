package com.project.social_media_app.dto.response;

import com.project.social_media_app.model.UserImage;
import lombok.*;
import org.springframework.core.io.Resource;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserImageResponse {
    private Resource resource;
    private UserImage userImage;
}
