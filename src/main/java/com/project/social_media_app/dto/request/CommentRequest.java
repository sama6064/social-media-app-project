package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentRequest {
    @NotBlank(message = "VALIDATION.COMMENT.CONTENT.NOT_BLANK")
    @Size(min = 1, max = 1000, message = "VALIDATION.COMMENT.CONTENT.SIZE")
    private String content;
}
