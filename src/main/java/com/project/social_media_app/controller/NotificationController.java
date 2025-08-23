package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.NotificationResponse;
import com.project.social_media_app.service.LikeService;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final UserMapper userMapper;

    // ✅ 1. رجّع كل الإشعارات لمستخدم معين
    @GetMapping("/all")
    public ResponseEntity<List<NotificationResponse>> getAllNotifications(Authentication principle) {
        return ResponseEntity.ok(notificationService.getAllNotifications(userMapper.principleToUserId(principle)));
    }

    // ✅ 2. رجّع الإشعارات اللي لسه متقريتش
    @GetMapping("/all/unread")
    public ResponseEntity<List<NotificationResponse>> getUnreadNotifications(Authentication principle) {
        return ResponseEntity.ok(notificationService.getUnreadNotificationsByUserId(userMapper.principleToUserId(principle)));
    }

    // ✅ 3. علم إشعار كمقروء
    @PostMapping("/read/{notificationId}")
    public ResponseEntity<Void> markAsRead(@PathVariable Long notificationId) {
        notificationService.markAsRead(notificationId);
        return ResponseEntity.ok().build();
    }
}
