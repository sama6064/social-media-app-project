package com.project.social_media_app.dto.response;

import lombok.*;

@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
@Builder
public class PostImageDetailsResponse {
    private Long imageId;
    private String imageName;
    private String downloadUrl;
}

