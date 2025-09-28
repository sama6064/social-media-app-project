package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.LikeRequest;
import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.service.LikeService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/like")
@RequiredArgsConstructor
public class LikeController {
    private final LikeService likeService;
    private final UserMapper userMapper;

    @PostMapping
    public ResponseEntity<LikeResponse> likePost(@RequestBody LikeRequest request,
                                                 Authentication principle) {
        LikeResponse response = likeService.likePost(request, userMapper.principleToUserId(principle));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> unlikePost(@RequestBody LikeRequest request,
                                           Authentication principle) {
        likeService.unlikePost(request, userMapper.principleToUserId(principle));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count/{postId}")
    public ResponseEntity<Integer> countLikes(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.countLikes(postId));
    }

    @GetMapping("/users/{postId}")
    public ResponseEntity<List<UserResponseDto>> getUsersWhoLikedPost(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.getUsersWhoLikedPost(postId));
    }

    @GetMapping("/is-liked")
    public ResponseEntity<Boolean> isPostLikedByUser(@RequestBody LikeRequest request,
                                                     Authentication principle) {
        return ResponseEntity.ok(likeService.isPostLikedByUser(request, userMapper.principleToUserId(principle)));
    }
}
