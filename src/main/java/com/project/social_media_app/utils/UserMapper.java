package com.project.social_media_app.utils;

import com.project.social_media_app.dto.request.ProfileUpdateRequest;
import com.project.social_media_app.dto.request.RegistrationRequest;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.FollowsRepository;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserMapper {
    private final PasswordEncoder passwordEncoder;
    private final FollowsRepository followsRepository;
    private final ImageMapper imageMapper;

    public void mergeUserInfo(User user, ProfileUpdateRequest request) {
        if (StringUtils.isNotBlank(
                request.getFirstName())
                && !user.getFirstName().equals(request.getFirstName())) {
            user.setFirstName(request.getFirstName());
        }
        if (StringUtils.isNotBlank(
                request.getLastName())
                && !user.getLastName().equals(request.getLastName())) {
            user.setLastName(request.getLastName());
        }
        if (StringUtils.isNotBlank(request.getBio())) {
            user.setBio(request.getBio());
        }
        if (request.getGender() != null && !request.getGender().equals(user.getGender())) {
            user.setGender(request.getGender());
        }
        if (request.getBirthDate() != null
                && !request.getBirthDate().equals(user.getBirthDate())) {
            user.setBirthDate(request.getBirthDate());
        }
    }

    public User toUser(RegistrationRequest request) {
        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername().toLowerCase())
                .password(passwordEncoder.encode(request.getPassword()))
                .gender(request.getGender())
                .birthDate(request.getBirthDate())
                .build();
    }

    public UserResponseDto toDtoResponse(User user) {
        UserResponseDto response = UserResponseDto.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .birthDate(user.getBirthDate())
                .countOfFollowing(followsRepository.countByFollowerId(user.getId()))
                .countOfFollowers(followsRepository.countByFollowingId(user.getId()))
                .fullName(user.getFullName())
                .gender(user.getGender())
                .build();
        if (user.getBio() != null) {
            response.setBio(user.getBio());
        }
        if (!getAuthenticatedUser().getId().equals(user.getId())) {
            boolean iFollowHim = followsRepository.existsByFollowerIdAndFollowingId(getAuthenticatedUser().getId(),user.getId());
            response.setIFollowHim(iFollowHim);
        }
        if (user.getUserImage() != null) {
            response.setProfileImage(imageMapper.imageToDto(user.getUserImage()));
        }
        return response;
    }

    public List<UserResponseDto> toDtoResponse(List<User> users) {
        return users.stream()
                .map(this::toDtoResponse)
                .toList();
    }

    public UserBasicInfoResponse toBasicInfoDto(User user) {
        UserBasicInfoResponse response = UserBasicInfoResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .build();

        if (user.getUserImage() != null) {
            response.setUserProfileImage(imageMapper.imageToDto(user.getUserImage()));
        }
        return response;
    }

    public List<UserBasicInfoResponse> toBasicInfoDto(List<User> users) {
        return users.stream()
                .map(this::toBasicInfoDto)
                .toList();
    }

    public Long principleToUserId(Authentication principle) {
        return ((User) principle.getPrincipal()).getId();
    }

    public User getAuthenticatedUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

}