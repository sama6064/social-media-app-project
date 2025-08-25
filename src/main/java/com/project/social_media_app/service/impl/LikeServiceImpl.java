package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Like;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.LikeRepository;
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
    private final LikeMapper likeMapper;
    private final UserMapper userMapper;


    @Override
    public LikeResponse likePost(Long postId, Long userId) {
        if (likeRepository.existsByPostIdAndUserId(postId, userId)) {
            throw new BusinessException(ErrorCode.LIKE_CONFLICT, "User already liked this post");
        }
        Like like = likeMapper.toEntity(postId, userId);
        likeRepository.save(like);
        notificationService.likeNotificationRequest(userId, postId);
        return likeMapper.toResponse(like);
    }

    @Override
    public void unlikePost(Long postId, Long userId) {
        Like like = likeRepository.findByPostIdAndUserId(postId, userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.LIKE_CONFLICT, "like not found"));
        likeRepository.delete(like);
    }

    @Override
    public Integer countLikes(Long postId) {
        return likeRepository.countByPostId(postId);
    }

    @Override
    public List<UserBasicInfoResponse> getUsersWhoLikedPost(Long postId) {
        List<User> users = likeRepository.findByPostId(postId)
                .stream()
                .map(Like::getUser)
                .toList();
        return userMapper.toBasicInfoDto(users);
    }

    @Override
    public boolean isPostLikedByUser(Long postId, Long userId) {
        return likeRepository.existsByPostIdAndUserId(postId, userId);
    }
}
