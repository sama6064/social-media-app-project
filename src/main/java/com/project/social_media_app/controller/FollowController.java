package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.service.FollowService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/follows")
@RequiredArgsConstructor
public class FollowController {

    private final FollowService followService;
    private final UserMapper userMapper;

    @GetMapping("/{userId}/followers/count")
    public ResponseEntity<Integer> getFollowersCount(@PathVariable Long userId) {
        return ResponseEntity.ok(followService.getFollowersCount(userId));
    }

    @GetMapping("/{userId}/following/count")
    public ResponseEntity<Integer> getFollowingCount(@PathVariable Long userId) {
        return ResponseEntity.ok(followService.getFollowingCount(userId));
    }

    @GetMapping("/{userId}/followers")
    public ResponseEntity<List<UserResponseDto>> getFollowers(@PathVariable Long userId) {
        return ResponseEntity.ok(followService.getFollowers(userId));
    }

    @GetMapping("/{userId}/following")
    public ResponseEntity<List<UserResponseDto>> getFollowing(@PathVariable Long userId) {
        return ResponseEntity.ok(followService.getFollowing(userId));
    }

    @PostMapping("/follow/{targetId}")
    public ResponseEntity<Void> followUser(Authentication principle, @PathVariable Long targetId) {
        followService.followUser(userMapper.principleToUserId(principle), targetId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/unfollow/{targetId}")
    public ResponseEntity<Void> unfollowUser(Authentication principle, @PathVariable Long targetId) {
        followService.unfollowUser(userMapper.principleToUserId(principle), targetId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/is-following/{targetId}")
    public ResponseEntity<Boolean> isFollowing(Authentication principle, @PathVariable Long targetId) {
        return ResponseEntity.ok(followService.isFollowing(userMapper.principleToUserId(principle), targetId));
    }
}
