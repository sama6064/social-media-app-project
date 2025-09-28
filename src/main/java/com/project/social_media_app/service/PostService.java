package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.response.PostResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PostService {

    PostResponse createPost(List<MultipartFile> files, PostAddRequest request, Long userId);

    List<PostResponse> getAllPosts();

    PostResponse getPostById(Long postId);

    void deletePost(Long postId, Long userId);

    List<PostResponse> getAllPostsByUserId(Long userId);
}
