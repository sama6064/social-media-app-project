package com.project.social_media_app.repository;

import com.project.social_media_app.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameIgnoreCase(String username);

    boolean existsByUsernameIgnoreCase(String email);


    @Modifying
    @Transactional
    @Query("DELETE FROM User u WHERE u.isDeleted = true AND u.deletionDate <= :expirationDate")
    int deleteAllExpiredAccounts(LocalDate expirationDate);

    // JPQL
        @Query("""
           SELECT DISTINCT u FROM User u
           WHERE LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
        List<User>findByFullNameOrUsername (@Param("keyword") String keyword);


}
