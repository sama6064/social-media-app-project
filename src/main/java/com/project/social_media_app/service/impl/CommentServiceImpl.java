package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Comment;
import com.project.social_media_app.repository.CommentRepository;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.service.CommentService;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.CommentMapper;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final NotificationService notificationService;
    private final CommentMapper commentMapper;
    private final UserMapper userMapper;

    @Override
    public CommentResponse addComment(Long userId, CommentRequest request,Long postId) {
        Comment comment = commentMapper.toEntity(userId, request,postId);
        Comment savedComment = commentRepository.save(comment);
        // Send Notification
        notificationService.commentNotificationRequest(userId,postId);
        return commentMapper.toResponse(savedComment);
    }

    @Override
    public List<CommentResponse> getCommentsByPost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new BusinessException(ErrorCode.POST_NOT_FOUND);
        }
        return commentMapper.toResponses(commentRepository.findByPostIdOrderByCreatedAtDesc(postId));
    }


    @Override
    public CommentResponse updateComment(Long commentId, CommentRequest request) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMMENT_NOT_FOUND));

        if (!comment.getUser().getId().equals(userMapper.getAuthenticatedUser().getId())) {
            throw new BusinessException(ErrorCode.BAD_CREDENTIALS,
                    "Updating Comment Not Allowed For You " +
                    "(Only comment owner)");
        }
        comment.setContent(request.getContent());
        commentRepository.save(comment);
        return commentMapper.toResponse(comment);
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMMENT_NOT_FOUND));
        Long authenticatedUserId = userMapper.getAuthenticatedUser().getId();
        if (!comment.getUser().getId().equals(authenticatedUserId) &&
            !comment.getPost().getUser().getId().equals(authenticatedUserId)) {
            throw new BusinessException(ErrorCode.BAD_CREDENTIALS,
                    "Deleting Comment Not Allowed For You " +
                            "(Only comment owner or post owner can delete)");
        }
        commentRepository.delete(comment);
    }
}
