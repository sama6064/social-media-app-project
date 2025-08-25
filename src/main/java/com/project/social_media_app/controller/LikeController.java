package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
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
@RequestMapping("/likes")
@RequiredArgsConstructor
public class LikeController {
    private final LikeService likeService;
    private final UserMapper userMapper;

    @PostMapping("/like")
    public ResponseEntity<LikeResponse> likePost(@RequestParam Long postId,
                                                 Authentication principle) {
        LikeResponse response = likeService.likePost(postId, userMapper.principleToUserId(principle));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/unlike")
    public ResponseEntity<Void> unlikePost(@RequestParam Long postId,
                                           Authentication principle) {
        likeService.unlikePost(postId, userMapper.principleToUserId(principle));
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> countLikes(@RequestParam Long postId) {
        return ResponseEntity.ok(likeService.countLikes(postId));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserBasicInfoResponse>> getUsersWhoLikedPost(@RequestParam Long postId) {
        return ResponseEntity.ok(likeService.getUsersWhoLikedPost(postId));
    }

    @GetMapping("/is-i-liked")
    public ResponseEntity<Boolean> isPostLikedByUser(@RequestParam Long postId,
                                                     Authentication principle) {
        return ResponseEntity.ok(likeService.isPostLikedByUser(postId, userMapper.principleToUserId(principle)));
    }
}
