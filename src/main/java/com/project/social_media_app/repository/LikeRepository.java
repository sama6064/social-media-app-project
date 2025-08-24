package com.project.social_media_app.repository;

import com.project.social_media_app.model.Like;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    boolean existsByPostIdAndUserId(Long postId, Long userId);

    Optional<Like> findByPostIdAndUserId(Long postId, Long userId);

    List<Like> findByPostId(Long postId);

    int countByPostId(Long postId);
}
