package com.project.social_media_app.repository;

import com.project.social_media_app.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long> {
//    List<Comment> findByUserId(Long userId);

    List<Comment> findByPostIdOrderByCreatedAtDesc(Long postId);
    int countByPostId(Long postId);
}
