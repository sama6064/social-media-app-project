package com.project.social_media_app.controller;

import com.project.social_media_app.dto.request.*;
import com.project.social_media_app.dto.response.AuthenticationResponse;
import com.project.social_media_app.dto.response.ResetPasswordResponse;
import com.project.social_media_app.service.AuthenticationService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(
            @Valid
            @RequestBody final RegistrationRequest request) {
        this.authenticationService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @Valid
            @RequestBody final AuthenticationRequest request) {
        return ResponseEntity.ok(this.authenticationService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refresh(
            @RequestBody final RefreshRequest request) {
        return ResponseEntity.ok(this.authenticationService.refreshToken(request));
    }

    @PostMapping("/password/forget-password")
    public ResponseEntity<ResetPasswordResponse> forgetPassword(
            @Valid
            @RequestBody final ForgetPasswordRequest request) throws MessagingException {
        return ResponseEntity.ok(this.authenticationService.forgetPassword(request));
    }

    @PostMapping("/password/reset-password")
    public ResponseEntity<ResetPasswordResponse> resetPassword(
            @Valid
            @RequestBody final ResetPasswordRequest request) {
        return ResponseEntity.ok(this.authenticationService.resetPassword(request));
    }
}
