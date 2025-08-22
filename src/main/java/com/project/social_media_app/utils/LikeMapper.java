package com.project.social_media_app.utils;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Like;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LikeMapper {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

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

    public Like toEntity(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        return Like.builder()
                .post(post)
                .user(user)
                .build();
    }
}
