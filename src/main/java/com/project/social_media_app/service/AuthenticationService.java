package com.project.social_media_app.service;


import com.project.social_media_app.dto.request.*;
import com.project.social_media_app.dto.response.AuthenticationResponse;
import com.project.social_media_app.dto.response.ResetPasswordResponse;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;

public interface AuthenticationService {
    AuthenticationResponse login(AuthenticationRequest request);

    void register(RegistrationRequest request);

    AuthenticationResponse refreshToken(RefreshRequest request);

    ResetPasswordResponse forgetPassword(ForgetPasswordRequest request) throws MessagingException;

    @Transactional
    ResetPasswordResponse resetPassword(ResetPasswordRequest request);
}
