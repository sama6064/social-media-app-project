package com.project.social_media_app.dto.response;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PostResponse {
    private Long id;
    private String content;
    private Integer totalLikes;
    private Integer totalComments;
    private UserBasicInfoResponse user;
//    @Deprecated
//    private Long userId;
    private LocalDateTime creationDate;
    private LocalDateTime lastModifiedDate;
    private List<PostImageDetailsResponse> images;
    private boolean isILiked = false;
}
