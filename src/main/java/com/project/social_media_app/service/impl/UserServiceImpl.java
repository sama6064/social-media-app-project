package com.project.social_media_app.service.impl;


import com.project.social_media_app.dto.request.ChangePasswordRequest;
import com.project.social_media_app.dto.request.ProfileUpdateRequest;
import com.project.social_media_app.dto.response.DeleteAccountResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.FollowService;
import com.project.social_media_app.service.UserService;
import com.project.social_media_app.utils.ImageMapper;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final ImageMapper imageMapper;
    private final FollowService followService;

    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with this username: " + username));
    }

    @Override
    public void updateProfileInfo(ProfileUpdateRequest request, Long userId) {
        final User savedUser = findById(userId);
        this.userMapper.mergeUserInfo(savedUser, request);
        this.userRepository.save(savedUser);
    }

    @Override
    public void changePassword(ChangePasswordRequest request, Long userId) {
        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new BusinessException(ErrorCode.CHANGE_PASSWORD_MISMATCH);
        }
        final User savedUser = findById(userId);

        if (!this.passwordEncoder.matches(request.getCurrentPassword(), savedUser.getPassword())) {
            throw new BusinessException(ErrorCode.INVALID_CURRENT_PASSWORD);
        }
        final String encoded = this.passwordEncoder.encode(request.getNewPassword());
        savedUser.setPassword(encoded);
        this.userRepository.save(savedUser);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND, id));
    }

    // soft delete account
    @Override
    public DeleteAccountResponse deleteAccount(Long userId) {
        User user = findById(userId);
        user.setDeleted(true);
        user.setDeletionDate(LocalDate.now());
        userRepository.save(user);

        LocalDate restoreDeadline = user.getDeletionDate().plusDays(30);
        return DeleteAccountResponse.builder()
                .message("Deleted Successfully, You can restore the account before %s"
                        .formatted(restoreDeadline))
                .build();
    }

    @Override
    public UserResponseDto unDeleteAccount(Long userId) {
        User user = findById(userId);
        if (!user.isDeleted()) {
            throw new BusinessException(ErrorCode.USER_ALREADY_ACTIVE);
        }
        LocalDate restoreDeadline = user.getDeletionDate().plusDays(30);
        if (LocalDate.now().isAfter(restoreDeadline)) {
            throw new BusinessException(ErrorCode.PERIOD_EXPIRED);
        }
        user.setDeleted(false);
        user.setDeletionDate(null);
        userRepository.save(user);
        UserResponseDto dto = userMapper.toDtoResponse(user);
        if (user.getUserImage() != null) {
            dto.setProfileImage(imageMapper.imageToDto(user.getUserImage()));
        }
        dto.setCountOfFollowing(followService.getFollowingCount(user.getId()));
        dto.setCountOfFollowers(followService.getFollowersCount(user.getId()));
        return dto;
    }

    @Override
    public UserResponseDto findUserInfoById(Long userId) {
        User user = findById(userId);
        Boolean iFollowHim = null;
        if (!getAuthenticatedUser().equals(userId)){
            iFollowHim = followService.isFollowing(getAuthenticatedUser(),userId);
        }
        UserResponseDto dto = userMapper.toDtoResponse(user);
        if (user.getUserImage() != null) {
            dto.setProfileImage(imageMapper.imageToDto(user.getUserImage()));
        }
        dto.setIFollowHim(iFollowHim);
        dto.setCountOfFollowing(followService.getFollowingCount(user.getId()));
        dto.setCountOfFollowers(followService.getFollowersCount(user.getId()));
        return dto;
    }

    @Override
    public List<UserResponseDto> findByUsernameOrFullName(String value) {
        return userRepository.findByFullNameOrUsername(value)
                .stream()
                .map(u -> {
                    UserResponseDto dto = userMapper.toDtoResponse(u);
                    if (u.getUserImage() != null) {
                        dto.setProfileImage(imageMapper.imageToDto(u.getUserImage()));
                    }
                    dto.setCountOfFollowing(followService.getFollowingCount(u.getId()));
                    dto.setCountOfFollowers(followService.getFollowersCount(u.getId()));
                    return dto;
                }).toList();
    }

    @Override
    public List<UserResponseDto> findAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(u -> {
                    UserResponseDto dto = userMapper.toDtoResponse(u);
                    if (u.getUserImage() != null) {
                        dto.setProfileImage(imageMapper.imageToDto(u.getUserImage()));
                    }
                    dto.setCountOfFollowing(followService.getFollowingCount(u.getId()));
                    dto.setCountOfFollowers(followService.getFollowersCount(u.getId()));
                    return dto;
                }).toList();
    }

    @Override
    public UserResponseDto findByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        UserResponseDto dto = userMapper.toDtoResponse(user);
        if (user.getUserImage() != null) {
            dto.setProfileImage(imageMapper.imageToDto(user.getUserImage()));
        }
        dto.setCountOfFollowing(followService.getFollowingCount(user.getId()));
        dto.setCountOfFollowers(followService.getFollowersCount(user.getId()));
        return dto;
    }

    private Long getAuthenticatedUser() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new BadCredentialsException("You have to Login");
        }
        final User user = (User) authentication.getPrincipal();
        return user.getId();
    }
}