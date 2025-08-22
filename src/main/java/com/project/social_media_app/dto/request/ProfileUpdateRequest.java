package com.project.social_media_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileUpdateRequest {

//    @NotBlank(message = "VALIDATION.REGISTRATION.FIRSTNAME.NOT_BLANK")
    @Size(min = 1, max = 25, message = "VALIDATION.REGISTRATION.FIRSTNAME.SIZE")
    private String firstName;

//    @NotBlank(message = "VALIDATION.REGISTRATION.LASTNAME.NOT_BLANK")
    @Size(min = 1, max = 25, message = "VALIDATION.REGISTRATION.LASTNAME.SIZE")
    private String lastName;

    private String bio;
    private LocalDate birthDate;
}
