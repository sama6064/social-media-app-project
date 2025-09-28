package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.model.Comment;

import java.util.List;

public interface CommentService {
    CommentResponse addComment(Long userId, CommentRequest request);
    List<CommentResponse> getCommentsByPost(Long postId);
    CommentResponse updateComment(Long commentId, String newContent);
    void deleteComment(Long commentId);
}

