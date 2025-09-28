package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.LikeRequest;
import com.project.social_media_app.dto.request.NotificationRequest;
import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.*;
import com.project.social_media_app.model.common.NotificationType;
import com.project.social_media_app.repository.LikeRepository;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.LikeService;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.LikeMapper;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LikeServiceImpl implements LikeService {

    private final LikeRepository likeRepository;
    private final NotificationService notificationService;
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final LikeMapper likeMapper;
    private final UserMapper userMapper;


    @Override
    public LikeResponse likePost(LikeRequest request, Long userId) {
        // لو اليوزر عمل لايك قبل كدا
        if (likeRepository.existsByPostIdAndUserId(request.getPostId(), userId)) {
            throw new IllegalStateException("User already liked this post");
        }
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Like like = new Like();
        like.setPost(post);
        like.setUser(user);
        likeRepository.save(like);

        String message = user.getUsername() + " Likes Your post " + post.getContent();
        NotificationRequest notificationRequest = NotificationRequest.builder()
                .type(NotificationType.LIKE)
                .post(post)
                .recipient(post.getUser())
                .sender(user)
                .message(message)
                .build();

        notificationService.createNotification(notificationRequest);
        return likeMapper.toResponse(like);
    }

    @Override
    public void unlikePost(LikeRequest request, Long userId) {
        Like like = likeRepository.findByPostIdAndUserId(request.getPostId(),userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.LIKE_CONFLICT,"like not found"));
        likeRepository.delete(like);
    }

    @Override
    public Integer countLikes(Long postId) {
        return likeRepository.countByPostId(postId);
    }

    @Override
    public List<UserResponseDto> getUsersWhoLikedPost(Long postId) {
        List<User> users = likeRepository.findByPostId(postId)
                .stream()
                .map(Like::getUser)
                .toList();
        return userMapper.toDtoResponse(users);
    }

    @Override
    public boolean isPostLikedByUser(LikeRequest request, Long userId) {
        return likeRepository.existsByPostIdAndUserId(request.getPostId(), userId);
    }
}
