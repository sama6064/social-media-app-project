package com.project.social_media_app.dto.request;

import com.project.social_media_app.model.common.Gender;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileUpdateRequest {

    @Size(min = 1, max = 25, message = "VALIDATION.UPDATE_PROFILE.FIRSTNAME.SIZE")
    private String firstName;

    @Size(min = 1, max = 25, message = "VALIDATION.UPDATE_PROFILE.LASTNAME.SIZE")
    private String lastName;

    @Size(max = 500, message = "VALIDATION.UPDATE_PROFILE.BIO.SIZE {Bio must be less than 500 characters}")
    private String bio;

    @Pattern(regexp = "^(19\\d{2}|200[0-9]|201[0-6])-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$",
            message = "VALIDATION.BIRTHDATE.INVALID {Must be born before 2017 and valid date},{Formated (yyyy-mm-dd)}")
    private String birthDate;

    @Pattern(regexp = "^(?i)(MALE|FEMALE|male|female)$",
            message = "VALIDATION.REGISTRATION.GENDER.INVALID {MUST BE (MALE, FEMALE)}")
    private String gender;

    public LocalDate getBirthDate() {
        if (this.birthDate == null) {
            return null;
        }
        return LocalDate.parse(this.birthDate);
    }

    public Gender getGender() {
        Gender eGender;
        if (this.gender.equalsIgnoreCase("MALE")) {
            eGender = Gender.MALE;
        } else {
            eGender = Gender.FEMALE;
        }
        return eGender;
    }
}
