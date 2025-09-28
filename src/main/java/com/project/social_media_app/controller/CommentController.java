package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.request.CommentUpdateRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.service.CommentService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final UserMapper userMapper;


    @PostMapping("/add")
    public ResponseEntity<CommentResponse> addComment(
            Authentication principle,
            @RequestBody CommentRequest request) {
        return ResponseEntity.ok(commentService.addComment(userMapper.principleToUserId(principle), request));
    }


    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentResponse>> getCommentsByPost(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPost(postId));
    }


    @PutMapping("/update/{commentId}")
    public ResponseEntity<CommentResponse> updateComment(
            @RequestBody CommentUpdateRequest request) {
        return ResponseEntity.ok(commentService.updateComment(request.getCommentId(), request.getContent()));
    }


    @DeleteMapping("/delete/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.ok("Comment deleted successfully");
    }
}

