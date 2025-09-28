package com.project.social_media_app.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;

@Getter
public enum ErrorCode {
    USER_NOT_FOUND("USER_NOT_FOUND","user not found with id %s",NOT_FOUND),
    CHANGE_PASSWORD_MISMATCH("CHANGE_PASSWORD_MISMATCH","Current password and new password are not the same",BAD_REQUEST),
    INVALID_CURRENT_PASSWORD("INVALID_CURRENT_PASSWORD","Current password are invalid",BAD_REQUEST),
    ACCOUNT_ALREADY_DEACTIVATED("ACCOUNT_ALREADY_DEACTIVATED","account already activated",BAD_REQUEST),
    EMAIL_ALREADY_EXISTS("EMAIL_ALREADY_EXISTS","email already exists",BAD_REQUEST),
    PHONE_ALREADY_EXISTS("PHONE_ALREADY_EXISTS","phone already exists",BAD_REQUEST),
    PASSWORD_MISMATCH("PASSWORD_MISMATCH","password don't match",BAD_REQUEST),
    ERR_USER_DISABLED("ERR_USER_DISABLED","user is disabled", UNAUTHORIZED),
    BAD_CREDENTIALS("BAD_CREDENTIALS","Username and / or password is incorrect", UNAUTHORIZED),
    USERNAME_NOT_FOUND("USERNAME_NOT_FOUND","username not found",NOT_FOUND),
    INTERNAL_EXCEPTION("INTERNAL_EXCEPTION","Internal server error",INTERNAL_SERVER_ERROR),
    USER_DELETED_EXCEPTION("USER_DELETED_EXCEPTION","User is already deleted", BAD_REQUEST),
    USER_ALREADY_ACTIVE("USER_ALREADY_ACTIVE","User is already active",BAD_REQUEST),
    PERIOD_EXPIRED("PERIOD_EXPIRED","period expired",BAD_REQUEST),
    IMAGE_NOT_FOUND("IMAGE_NOT_FOUND","no images for this user",NOT_FOUND),
    UPLOAD_IMAGE_FAILED("UPLOAD_IMAGE_FAILED","Uploading image failed",BAD_REQUEST),
    UN_EXPECTED_FOLLOW("UN_EXPECTED_FOLLOW","Can't Complete this follow",BAD_REQUEST),
    POST_NOT_FOUND("POST_NOT_FOUND","post not found", NOT_FOUND),
    UNAUTHORIZED_ACTION("UNAUTHORIZED_ACTION","unauthorized action", UNAUTHORIZED),
    COMMENT_NOT_FOUND("COMMENT_NOT_FOUND","Comment Not Found",NOT_FOUND),
    NOTIFICATION_NOT_FOUND("NOTIFICATION_NOT_FOUND","Notification Not Found",NOT_FOUND),
    LIKE_CONFLICT("LIKE_CONFLICT","like conflict",CONFLICT);


    private final String code;
    private final String defaultMessage;
    private final HttpStatus status;

    ErrorCode(String code, String defaultMessage, HttpStatus status) {
        this.code = code;
        this.defaultMessage = defaultMessage;
        this.status = status;
    }
}
