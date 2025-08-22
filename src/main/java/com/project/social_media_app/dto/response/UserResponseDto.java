package com.project.social_media_app.dto.response;


import com.project.social_media_app.model.common.Gender;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@Builder
@AllArgsConstructor
public class UserResponseDto {
    private Long userId;
    private String username;
    private String fullName;
    private UserImageDetailsResponse profileImage;
    private Integer countOfFollowers;
    private Integer countOfFollowing;
    private String bio;
    private LocalDate birthDate;
    private Gender gender;

    private Boolean iFollowHim;
}
