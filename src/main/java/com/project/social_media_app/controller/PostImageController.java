package com.project.social_media_app.controller;

import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.model.UserImage;
import com.project.social_media_app.service.PostImageService;
import com.project.social_media_app.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

@RestController
@RequestMapping("/posts/images")
@RequiredArgsConstructor
public class PostImageController {
    private final PostImageService postImageService;

    @GetMapping("/image")
    public ResponseEntity<Resource> downloadImage(@RequestParam Long imageId) throws SQLException {
        PostImage userImage = postImageService.findById(imageId);
        ByteArrayResource resource = new ByteArrayResource(userImage.getImage().getBytes(1, (int) userImage.getImage().length()));
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(userImage.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + userImage.getFileName() + "\"")
                .body(resource);
    }
}
