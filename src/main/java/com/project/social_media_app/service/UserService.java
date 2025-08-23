package com.project.social_media_app.service;


import com.project.social_media_app.dto.request.ChangePasswordRequest;
import com.project.social_media_app.dto.request.ProfileUpdateRequest;
import com.project.social_media_app.dto.response.DeleteAccountResponse;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.model.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    void updateProfileInfo(ProfileUpdateRequest request, Long userId);
    void changePassword(ChangePasswordRequest request , Long userId);

    DeleteAccountResponse deleteAccount(Long userId);
    void unDeleteAccount(Long userId);

    List<UserResponseDto> findAll();
    List<UserResponseDto> findByUsernameOrFullName(String keyword);

    UserResponseDto findUserInfoById(Long id);
    UserResponseDto findByUsername(String username);

    User findById(Long id);

    List<UserBasicInfoResponse> findAllWithPagination(Pageable pageable);
}
