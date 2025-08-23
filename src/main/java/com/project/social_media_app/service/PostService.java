package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.PostRequest;
import com.project.social_media_app.dto.response.PostResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostService {

    PostResponse createPost(PostRequest request, Long userId);

    List<PostResponse> getAllPosts();

    PostResponse getPostById(Long postId);

    void deletePost(Long postId, Long userId);

    List<PostResponse> getAllPostsByUserId(Long userId);

    PostResponse updatePostById(PostRequest request, Long postId, Long userId);


    List<PostResponse> getFeed(Long userId, Pageable pageable);
}
