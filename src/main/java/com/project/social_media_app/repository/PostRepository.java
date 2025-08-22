package com.project.social_media_app.repository;

import com.project.social_media_app.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
    List<Post> findAllByUserId(Long userId);

//    @Query("SELECT p FROM Post p " +
//            "WHERE p.user.id IN (SELECT f.following.id FROM Follows f WHERE f.follower.id = :userId)")
    @Query("SELECT p FROM Post p " +
            "JOIN Follows f ON p.user.id = f.following.id " +
            "WHERE f.follower.id = :userId " +
            "ORDER BY p.createdAt DESC")
    Page<Post> findFeedByUserId(Long userId, Pageable pageable);
}
