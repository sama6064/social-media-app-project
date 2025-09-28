package com.project.social_media_app.utils;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.model.Like;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeMapper {
    public LikeResponse toResponse(Like like) {
        return LikeResponse.builder()
                .id(like.getId())
                .userId(like.getUser().getId())
                .postId(like.getPost().getId())
                .build();
    }

    public List<LikeResponse> toResponses(List<Like> likes) {
        return likes.stream()
                .map(this::toResponse)
                .toList();
    }
}
