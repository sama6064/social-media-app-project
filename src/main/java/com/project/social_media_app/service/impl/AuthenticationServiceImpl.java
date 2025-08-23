package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.*;
import com.project.social_media_app.dto.response.AuthenticationResponse;
import com.project.social_media_app.dto.response.ResetPasswordResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.OtpToken;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.OtpTokenRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.security.JwtService;
import com.project.social_media_app.service.AuthenticationService;
import com.project.social_media_app.service.EmailService;
import com.project.social_media_app.utils.UserMapper;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final EmailService emailService;
    private final OtpTokenRepository otpTokenRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthenticationResponse login(AuthenticationRequest request) {
        final Authentication auth = this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                ));
        final User user = (User) auth.getPrincipal();
        final String token = this.jwtService.generateAccessToken(user.getUsername());
        final String refreshToken = this.jwtService.generateRefreshToken(user.getUsername());
        final String tokenType = "Bearer";
        return AuthenticationResponse.builder()
                .accessToken(token)
                .refreshToken(refreshToken)
                .tokenType(tokenType)
                .build();
    }

    @Override
    @Transactional
    public void register(RegistrationRequest request) {
        checkUsername(request.getUsername());
        checkPasswords(request.getPassword(), request.getConfirmPassword());

        final User user = this.userMapper.toUser(request);
        log.debug("Saving User {}", user);
        this.userRepository.save(user);
    }

    @Override
    public AuthenticationResponse refreshToken(RefreshRequest request) {
        final String newAccessToken = this.jwtService.refreshAccessToken(request.getRefreshToken());
        final String tokenType = "Bearer";
        return AuthenticationResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(request.getRefreshToken())
                .tokenType(tokenType)
                .build();
    }

    @Override
    @Transactional
    public ResetPasswordResponse forgetPassword(ForgetPasswordRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User Not Found"));
        OtpToken token = otpTokenRepository.findByUserId(user.getId())
                .orElseGet(OtpToken::new);
        token.setToken(generateOtp());
        token.setUser(user);
        token.setUsed(false);
        OtpToken savedNewToken = otpTokenRepository.save(token);
        // Send Email Using @Async
        CompletableFuture<String> emailFuture = emailService.sendEmail(
                user.getUsername(), user.getFullName(),
                token.getToken());
        // using join() to force wait -> will not continue the method without finishing this thread task
        emailFuture.whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Email failed: {}", ex.getMessage()); // خطأ
            } else {
                log.info("Email succeeded: {}", result); // نجاح
            }
        });
        return ResetPasswordResponse.builder()
                .message("Otp Sent Successfully")
                .username(savedNewToken.getUser().getUsername())
                .build();
    }

    @Transactional
    @Override
    public ResetPasswordResponse resetPassword(ResetPasswordRequest request){
        OtpToken savedToken = otpTokenRepository.findByToken(request.getOtp())
                .orElseThrow(() -> new BusinessException(ErrorCode.OTP_TOKEN_INVALID));
        if (!savedToken.isValid()) {
            throw new BusinessException(ErrorCode.OTP_TOKEN_INVALID);
        }
        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new BusinessException(ErrorCode.PASSWORD_MISMATCH);
        }
        User savedUser = userRepository.findById(savedToken.getUser().getId())
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        if (this.passwordEncoder.matches(request.getNewPassword(), savedUser.getPassword())) {
            throw new BusinessException(ErrorCode.CHANGE_PASSWORD_MISMATCH);
        }
        final String encoded = this.passwordEncoder.encode(request.getNewPassword());
        savedUser.setPassword(encoded);
        savedToken.markAsUsed();
        this.userRepository.save(savedUser);
        return ResetPasswordResponse.builder()
                .message("Password Changed Successfully")
                .username(savedUser.getUsername())
                .build();
    }


    private void checkUsername(String username) {
        final boolean usernameExists = this.userRepository.existsByUsernameIgnoreCase(username);
        if (usernameExists) {
            throw new BusinessException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
    }


    private void checkPasswords(String password, String confirmPassword) {
        if (password == null || !password.equals(confirmPassword)) {
            throw new BusinessException(ErrorCode.PASSWORD_MISMATCH);
        }
    }

    private String generateOtp() {
        return String.format("%06d", (int) (Math.random() * 1000000));
    }
}
