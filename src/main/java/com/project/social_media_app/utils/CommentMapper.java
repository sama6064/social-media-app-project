package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Comment;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentMapper {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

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

    public Comment toEntity(Long userId, CommentRequest request,Long postId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        return Comment.builder()
                .content(request.getContent())
                .post(post)
                .user(user)
                .build();
    }
}
