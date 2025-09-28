package com.project.social_media_app.repository;

import com.project.social_media_app.model.Follows;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FollowsRepository extends JpaRepository<Follows, Long> {

    List<Follows> findByFollowerId(Long followerId);

    List<Follows> findByFollowingId(Long followingId);


    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);

    void deleteByFollowerIdAndFollowingId(Long followerId, Long followingId);

    Integer countByFollowerId(Long follower);


    Integer countByFollowingId(Long following);
}
