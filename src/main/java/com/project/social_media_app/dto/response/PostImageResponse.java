package com.project.social_media_app.dto.response;

import com.project.social_media_app.model.PostImage;
import lombok.*;
import org.springframework.core.io.Resource;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostImageResponse {
    private Resource resource;
    private PostImage postImage;
}