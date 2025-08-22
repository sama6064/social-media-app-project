package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.CommentRequest;
import com.project.social_media_app.dto.response.CommentResponse;
import com.project.social_media_app.service.CommentService;
import com.project.social_media_app.utils.UserMapper;
import jakarta.validation.Valid;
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

    // 1️⃣ إضافة كومنت على بوست
    @PostMapping("/add")
    public ResponseEntity<CommentResponse> addComment(
            Authentication principle,
            @RequestParam Long postId,
            @Valid @RequestBody CommentRequest request) {
        return ResponseEntity.ok(commentService.addComment(userMapper.principleToUserId(principle), request,postId));
    }

    // 2️⃣ جلب كل الكومنتات لبوست معين
    @GetMapping("/by-post")
    public ResponseEntity<List<CommentResponse>> getCommentsByPost(@RequestParam Long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPost(postId));
    }

    // 4️⃣ تعديل كومنت
    @PutMapping("/update")
    public ResponseEntity<CommentResponse> updateComment(
            @RequestParam Long commentId,
            @Valid
            @RequestBody CommentRequest request) {
        return ResponseEntity.ok(commentService.updateComment(commentId, request));
    }

    // 5️⃣ حذف كومنت
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteComment(@RequestParam Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.noContent().build();
    }
}

