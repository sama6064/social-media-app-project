package com.project.social_media_app.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PostUpdateRequest {
    private String content;
}