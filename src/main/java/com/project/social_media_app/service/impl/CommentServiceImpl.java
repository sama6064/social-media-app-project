package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Comment;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.common.NotificationType;
import com.project.social_media_app.repository.CommentRepository;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.CommentService;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final NotificationService notificationService;
    private final CommentMapper commentMapper;

    @Override
    public CommentResponse addComment(Long userId, CommentRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setUser(user);
        comment.setPost(post);
        Comment savedComment = commentRepository.save(comment);

        // Send Notification
        if (!post.getUser().getId().equals(userId)) {
            String message = user.getUsername() + " commented on your post: " + request.getContent();
            NotificationRequest notificationRequest = NotificationRequest.builder()
                    .recipient(post.getUser())
                    .sender(user)
                    .type(NotificationType.COMMENT)
                    .message(message)
                    .post(post)
                    .build();
            notificationService.createNotification(notificationRequest);
        }
        return commentMapper.toResponse(savedComment);
    }

    @Override
    public List<CommentResponse> getCommentsByPost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new BusinessException(ErrorCode.POST_NOT_FOUND);
        }
        return commentMapper.toResponses(commentRepository.findByPostId(postId));
    }


    @Override
    public CommentResponse updateComment(Long commentId, String newContent) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMMENT_NOT_FOUND));
        comment.setContent(newContent);
        commentRepository.save(comment);
        return commentMapper.toResponse(comment);
    }

    @Override
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMMENT_NOT_FOUND));
        commentRepository.delete(comment);
    }
}
