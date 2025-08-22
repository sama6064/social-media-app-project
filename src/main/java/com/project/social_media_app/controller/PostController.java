package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.request.PostUpdateRequest;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.service.PostService;
import com.project.social_media_app.utils.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;
    private final UserMapper userMapper;

    @PostMapping("/create")
    public ResponseEntity<PostResponse> createPost(@RequestBody @Valid PostAddRequest request,
                                                   Authentication principle) {
        PostResponse response = postService.createPost(request, userMapper.principleToUserId(principle));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/all/by-user")
    public ResponseEntity<List<PostResponse>> getAllPostsByUser(@RequestParam Long userId) {
        return ResponseEntity.ok(postService.getAllPostsByUserId(userId));
    }

    @GetMapping("/get")
    public ResponseEntity<PostResponse> getPostById(@RequestParam Long postId) {
        return ResponseEntity.ok(postService.getPostById(postId));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deletePost(
            @RequestParam Long postId,
            Authentication principle) {
        postService.deletePost(postId, userMapper.principleToUserId(principle));
        return ResponseEntity.ok("Deleted Successfully");
    }

    @PatchMapping("/update")
    public ResponseEntity<PostResponse> updatePostById(
            @Valid
            @RequestBody PostUpdateRequest request,
            @RequestParam Long postId,
            Authentication principle){
        PostResponse response = postService.updatePostById(request,postId,userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/feed")
    public ResponseEntity<List<PostResponse>> getFeed(
            Authentication principle,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size);
        List<PostResponse> feed = postService.getFeed(userMapper.principleToUserId(principle), pageable);
        return ResponseEntity.ok(feed);
    }
    // TODO getAllFollowingPosts
}

