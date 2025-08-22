package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.request.PostUpdateRequest;
import com.project.social_media_app.dto.response.PostResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PostService {

    PostResponse createPost(PostAddRequest request, Long userId);

    List<PostResponse> getAllPosts();

    PostResponse getPostById(Long postId);

    void deletePost(Long postId, Long userId);

    List<PostResponse> getAllPostsByUserId(Long userId);

    PostResponse updatePostById(PostUpdateRequest request, Long postId, Long userId);


    List<PostResponse> getFeed(Long userId, Pageable pageable);
}
