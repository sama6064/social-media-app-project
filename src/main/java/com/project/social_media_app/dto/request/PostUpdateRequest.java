package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PostUpdateRequest {
    @Size(max = 1000, message = "Post content cannot exceed 1000 characters")
    private String content;
}