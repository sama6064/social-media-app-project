package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.ChangePasswordRequest;
import com.project.social_media_app.dto.request.ProfileUpdateRequest;
import com.project.social_media_app.dto.response.DeleteAccountResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.service.UserService;
import com.project.social_media_app.utils.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PatchMapping("/me/profile")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void updateProfileInfo(
            @RequestBody @Valid final ProfileUpdateRequest request,
            final Authentication principle
    ) {
        this.userService.updateProfileInfo(request, userMapper.principleToUserId(principle));
    }

    @PatchMapping("/me/password")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void changePassword(
            @RequestBody @Valid final ChangePasswordRequest request,
            final Authentication principle
    ) {
        this.userService.changePassword(request, userMapper.principleToUserId(principle));
    }

    @DeleteMapping("/me")
    public ResponseEntity<DeleteAccountResponse> deleteAccount(final Authentication principle) {
        DeleteAccountResponse response = userService.deleteAccount(userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/me/restore")
    public ResponseEntity<UserResponseDto> restoreAccount(final Authentication principle) {
        UserResponseDto response = userService.unDeleteAccount(userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDto>> searchUsers(@RequestParam String value) {
        List<UserResponseDto> results = userService.findByUsernameOrFullName(value);
        return ResponseEntity.ok(results);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<UserResponseDto> findById(@PathVariable Long id) {
        UserResponseDto user = userService.findUserInfoById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserResponseDto> findByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserResponseDto>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }
}