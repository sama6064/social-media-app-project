package com.project.social_media_app.repository;

import com.project.social_media_app.model.Follows;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface FollowsRepository extends JpaRepository<Follows, Long> {
    /*رجّع كل الناس اللي user بيتابعهم
      SELECT u.*
      FROM users u
      JOIN follows f ON u.id = f.follower_id
      WHERE f.following_id = :userId;
           */
    List<Follows> findByFollowerId(Long followerId);

    // رجّع كل الناس اللي بيتابعوا user
    List<Follows> findByFollowingId(Long followingId);


    //  لمنع تكرار اني اتابع نفس الشخص اكتر من مرة

    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);

    // مسح العلاقة (unfollow)
    @Transactional
    int deleteByFollowerIdAndFollowingId(Long followerId, Long followingId);

    /* عدد اللي user بيتابعه اليوزر عنده كام متابع
    SELECT COUNT(*)
    FROM follows
    WHERE following_id = :userId; -> عدد الي بيتابع الشخص ده
    */
    Integer countByFollowerId(Long follower);

    /* اليوزر بيتابع كام واحد
    SELECT COUNT(*)
    FROM follows
    WHERE follower_id = :userId;
    */
    Integer countByFollowingId(Long following);
}
