package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/follows")
@RequiredArgsConstructor
public class FollowController {

    private final FollowService followService;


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

    @PostMapping("/{myId}/follow/{targetId}")
    public ResponseEntity<Void> followUser(@PathVariable Long myId, @PathVariable Long targetId) {
        followService.followUser(myId, targetId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{myId}/unfollow/{targetId}")
    public ResponseEntity<Void> unfollowUser(@PathVariable Long myId, @PathVariable Long targetId) {
        followService.unfollowUser(myId, targetId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{myId}/is-following/{targetId}")
    public ResponseEntity<Boolean> isFollowing(@PathVariable Long myId, @PathVariable Long targetId) {
        return ResponseEntity.ok(followService.isFollowing(myId, targetId));
    }
}
