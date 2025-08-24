package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PostRequest {
    @Size(min = 1, max = 5000, message = "VALIDATION.POST.CONTENT.SIZE {Post must be between 1 and 5000 characters}")
    private String content;
}
