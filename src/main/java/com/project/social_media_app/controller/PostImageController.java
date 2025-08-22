package com.project.social_media_app.controller;

import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.PostImageResponse;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.service.PostImageService;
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
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/posts/images")
@RequiredArgsConstructor
public class PostImageController {
    private final PostImageService postImageService;
    private final UserMapper userMapper;

    @GetMapping("/image")
    public ResponseEntity<Resource> downloadImage(@RequestParam Long imageId) throws SQLException {
        PostImageResponse response = postImageService.findById(imageId);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(response.getPostImage().getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + response.getPostImage().getFileName() + "\"")
                .body(response.getResource());
    }

    @PostMapping("/upload")
    public ResponseEntity<List<PostImageDetailsResponse>> saveProfileImage(
            @RequestParam List<MultipartFile> files,
            @RequestParam Long postId,
            Authentication principle) {
        List<PostImageDetailsResponse> responses = postImageService.savePostImages(files, postId,userMapper.principleToUserId(principle));
        return ResponseEntity.status(CREATED).body(responses);
    }
}
