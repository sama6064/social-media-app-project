package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostMapper {

    private final UserRepository userRepository;
    private final LikeService likeService;


    public Post toEntity(PostAddRequest request,Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()
                        -> new BusinessException(ErrorCode.USER_NOT_FOUND,userId));

        Post post = new Post();
        post.setContent(request.getContent());
        post.setUser(user);
        return post;
    }

    public PostResponse toResponse(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .creationDate(post.getCreatedAt())
                .lastModifiedDate(post.getLastModifiedDate())
                .userId(post.getUser().getId())
                .totalLikes(post.getLikes().size())
                .totalComments(post.getComments().size())
                .images(post.getPostImages() == null ? List.of() :
                                post.getPostImages().stream()
                                .map(img ->
                                        new PostImageDetailsResponse(img.getId(),
                                                img.getFileName(), post.getId()))
                                        .toList())
                .build();
    }

    public List<PostResponse> toResponses(List<Post> posts) {
        return posts.stream()
                .map(this::toResponse)
                .toList();
    }
}

