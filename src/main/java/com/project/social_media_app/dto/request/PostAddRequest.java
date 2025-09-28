package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostAddRequest {
    @Size(max = 1000, message = "Post content cannot exceed 1000 characters")
    private String content;
}
