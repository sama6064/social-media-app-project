package com.project.social_media_app.service;


import com.project.social_media_app.dto.request.AuthenticationRequest;
import com.project.social_media_app.dto.request.RefreshRequest;
import com.project.social_media_app.dto.request.RegistrationRequest;
import com.project.social_media_app.dto.response.AuthenticationResponse;

public interface AuthenticationService {
    AuthenticationResponse login(AuthenticationRequest request);

    void register(RegistrationRequest request);

    AuthenticationResponse refreshToken(RefreshRequest request);
}
