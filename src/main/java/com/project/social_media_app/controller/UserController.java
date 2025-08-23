package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.ChangePasswordRequest;
import com.project.social_media_app.dto.request.ProfileUpdateRequest;
import com.project.social_media_app.dto.response.DeleteAccountResponse;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.service.UserService;
import com.project.social_media_app.utils.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    public ResponseEntity<Void> updateProfileInfo(
            @RequestBody @Valid final ProfileUpdateRequest request,
            final Authentication principle
    ) {
        this.userService.updateProfileInfo(request, userMapper.principleToUserId(principle));
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/me/password")
    public ResponseEntity<Void> changePassword(
            @RequestBody @Valid final ChangePasswordRequest request,
            final Authentication principle
    ) {
        this.userService.changePassword(request, userMapper.principleToUserId(principle));
        return ResponseEntity.noContent().build();
    }

    /**
     * @ResponseStatus (code = HttpStatus.NO_CONTENT)->  body is important as I want message , date of delete , date of restoreUntil
     * "message": "Deleted Successfully",
     * "deletedAt": "Date",
     * "restoreUntil": "Date"
     */
    @DeleteMapping("/me")
    public ResponseEntity<DeleteAccountResponse> deleteAccount(final Authentication principle) {
        DeleteAccountResponse response = userService.deleteAccount(userMapper.principleToUserId(principle));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/me/restore")
    public ResponseEntity<Void> restoreAccount(final Authentication principle) {
        userService.unDeleteAccount(userMapper.principleToUserId(principle));
        return ResponseEntity.noContent().build();
    }

    /**
     * Returns a list of users matching username, firstName, or lastName.
     */
    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDto>> searchUsers(@RequestParam String keyword) {
        List<UserResponseDto> results = userService.findByUsernameOrFullName(keyword);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> findMe(final Authentication principle) {
        UserResponseDto responseDto = userService.findUserInfoById(userMapper.principleToUserId(principle));
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<UserResponseDto> findById(@PathVariable Long id) {
        UserResponseDto responseDto = userService.findUserInfoById(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserResponseDto> findByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserResponseDto>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("all/pagination")
    public ResponseEntity<List<UserBasicInfoResponse>> getRandomUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<UserBasicInfoResponse> users = userService.findAllWithPagination(pageable);
        return ResponseEntity.ok(users);
    }
}