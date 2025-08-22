package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.request.PostUpdateRequest;
import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.dto.response.UserForPostResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.CommentRepository;
import com.project.social_media_app.repository.LikeRepository;
import com.project.social_media_app.repository.UserRepository;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostMapper {

    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;
    private final UserMapper userMapper;


    public void mergePostInfo(Post post, PostUpdateRequest request) {
        if (StringUtils.isNotBlank(
                request.getContent())
                && !post.getContent().equals(request.getContent())) {
            post.setContent(request.getContent());
        }
    }

    // 🟢 PostAddRequest -> Post
    public Post toEntity(PostAddRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()
                        -> new BusinessException(ErrorCode.USER_NOT_FOUND, userId));
        return Post.builder()
                .content(request.getContent())
                .user(user)
                .build();
    }

    // 🟢 Post -> PostGetResponse
    public PostResponse toResponse(Post post) {
        UserResponseDto userResponseDto = userMapper.toDtoResponse(post.getUser());
        UserForPostResponse userForPostResponse =
                UserForPostResponse.builder()
                        .userId(userResponseDto.getUserId())
                        .fullName(userResponseDto.getFullName())
                        .build();
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .creationDate(post.getCreatedAt())
                .lastModifiedDate(post.getLastModifiedDate())
                .user(userForPostResponse)
                .totalLikes(likeRepository.countByPostId(post.getId()))
                .totalComments(commentRepository.countByPostId(post.getId()))
                .isILiked(likeRepository.existsByPostIdAndUserId(post.getId(), userMapper.getAuthenticatedUser().getId()))
                .images(post.getPostImages() == null ? List.of() :
                        post.getPostImages().stream()
                                .map(img ->
                                        new PostImageDetailsResponse(img.getId(),
                                                img.getFileName(), post.getId()))
                                .toList())
                .build();
    }

    public List<PostResponse> toResponse(List<Post> posts) {
        return posts.stream()
                .map(this::toResponse)
                .toList();
    }
}

