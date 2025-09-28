package com.project.social_media_app.repository;

import com.project.social_media_app.model.PostImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostImageRepository extends JpaRepository<PostImage,Long> {
    List<PostImage> findAllByPostId(Long postId);
}
