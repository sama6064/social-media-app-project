package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageResponse;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;

import static org.springframework.http.HttpStatus.CREATED;

// TODO
@RestController
@RequestMapping("/users/images")
@RequiredArgsConstructor
public class UserImageController {
    private final UserImageService userImageService;
    private final UserMapper userMapper;


    @PostMapping("/me/upload")
    public ResponseEntity<UserImageDetailsResponse> saveProfileImage(@RequestParam MultipartFile file, Authentication principle) {
        UserImageDetailsResponse response =
                userImageService.saveProfileImage(file, userMapper.principleToUserId(principle));
        return ResponseEntity.status(CREATED).body(response);
    }

    @GetMapping("/image")
    public ResponseEntity<Resource> downloadImage(@RequestParam Long userId) throws SQLException{
        UserImageResponse response = userImageService.getImageByUserId(userId);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(response.getUserImage().getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + response.getUserImage().getFileName() + "\"")
                .body(response.getResource());
    }

    @GetMapping("/me/image")
    public ResponseEntity<Resource> downloadImage(Authentication principle) throws SQLException{
        UserImageResponse response = userImageService.getImageByUserId(userMapper.principleToUserId(principle));
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(response.getUserImage().getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + response.getUserImage().getFileName() + "\"")
                .body(response.getResource());
    }

    @PutMapping("/me/image/update")
    public ResponseEntity<UserImageDetailsResponse> updateImage(Authentication principle,
                                                                @RequestBody MultipartFile file) throws SQLException{
        UserImageDetailsResponse response =
                userImageService.updateImageByUserId(file, userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/me/image/delete")
    public ResponseEntity<String> deleteImage(Authentication principle) {
        userImageService.deleteImageByUserId(userMapper.principleToUserId(principle));
        return ResponseEntity.ok("Deleted Successfully");
    }
}
