package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.model.UserImage;
import com.project.social_media_app.service.UserImageService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;

import static org.springframework.http.HttpStatus.CREATED;

// TODO
@RestController
@RequestMapping("/user/images")
@RequiredArgsConstructor
public class UserImageController {
    private final UserImageService userImageService;
    private final UserMapper userMapper;


    @PostMapping("/upload")
    public ResponseEntity<UserImageDetailsResponse> saveProfileImage(@RequestParam MultipartFile file, Authentication principle) {
        UserImageDetailsResponse response =
                userImageService.saveProfileImage(file, userMapper.principleToUserId(principle));
        return ResponseEntity.status(CREATED).body(response);
    }

    @GetMapping("/image")
    public ResponseEntity<Resource> downloadImage(@RequestParam Long userId) throws SQLException {
        UserImage userImage = userImageService.getImageByUserId(userId);
        ByteArrayResource resource = new ByteArrayResource(userImage.getImage().getBytes(1, (int) userImage.getImage().length()));
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(userImage.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + userImage.getFileName() + "\"")
                .body(resource);
    }

    @PutMapping("/image/update")
    public ResponseEntity<UserImageDetailsResponse> updateImage(Authentication principle,
                                                                @RequestBody MultipartFile file) {
        UserImageDetailsResponse response =
                userImageService.updateImageByUserId(file, userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/image/delete")
    public ResponseEntity<String> deleteImage(Authentication principle) {
        userImageService.deleteImageByUserId(userMapper.principleToUserId(principle));
        return ResponseEntity.ok("Deleted Successfully");
    }
}
