package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.model.Comment;
import com.project.social_media_app.model.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentMapper {

    public CommentResponse toResponse(Comment comment){
        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .creationDate(comment.getCreatedAt())
                .lastModifiedDate(comment.getLastModifiedDate())
                .userId(comment.getUser().getId())
                .postId(comment.getPost().getId())
                .build();
    }

    public List<CommentResponse> toResponses(List<Comment> comments) {
        return comments.stream()
                .map(this::toResponse)
                .toList();
    }
}
