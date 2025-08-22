package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentRequest {
    @NotBlank(message = "VALIDATION.COMMENT.CONTENT.NOT_BLANK")
    private String content;
}
