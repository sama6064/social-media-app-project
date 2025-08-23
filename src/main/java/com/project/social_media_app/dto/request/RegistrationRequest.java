package com.project.social_media_app.dto.request;

import com.project.social_media_app.model.common.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationRequest {
    @NotBlank(message = "VALIDATION.REGISTRATION.FIRSTNAME.NOT_BLANK")
    @Size(min = 1, max = 50, message = "VALIDATION.REGISTRATION.FIRSTNAME.SIZE")
    private String firstName;

    @NotBlank(message = "VALIDATION.REGISTRATION.LASTNAME.NOT_BLANK")
    @Size(min = 1, max = 50, message = "VALIDATION.REGISTRATION.LASTNAME.SIZE")
    private String lastName;

    @NotBlank(message = "VALIDATION.REGISTRATION.USERNAME.NOT_BLANK")
    @Size(min = 1, max = 40, message = "VALIDATION.REGISTRATION.USERNAME.SIZE")
    @Pattern(regexp = "^[A-Za-z0-9_]+@[A-Za-z.-]+\\.[A-Za-z]{2,}$"
            , message = "VALIDATION.REGISTRATION.USERNAME.NOT_FORMATED {mohamed@ntg.com}")
    private String username;

//    @NotBlank(message = "VALIDATION.REGISTRATION.PHONE.NOT_BLANK")
//    // only 10 -> 13 digits
//    @Pattern(
//            regexp = "^\\+?[0-9]{10,13}$",
//            message = "VALIDATION.REGISTRATION.PHONE.FORMAT\n {+201147513145}"
//    )
//    private String phoneNumber;

    @NotBlank(message = "VALIDATION.REGISTRATION.PASSWORD.NOT_BLANK")
    @Size(min = 8, max = 50, message = "VALIDATION.REGISTRATION.PASSWORD.SIZE")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*\\W).*$",
            message = """
                    VALIDATION.REGISTRATION.PASSWORD.WEAK ,
                    {"Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character."}
                    """)
    private String password;

    @NotBlank(message = "VALIDATION.REGISTRATION.PASSWORD.NOT_BLANK")
    @Size(min = 8, max = 50, message = "VALIDATION.REGISTRATION.PASSWORD.SIZE")
    private String confirmPassword;

    @NotNull(message = "VALIDATION.REGISTRATION.GENDER.NOT_NULL")
    @Pattern(regexp = "^(?i)(MALE|FEMALE)$",
            message = "VALIDATION.REGISTRATION.GENDER.INVALID {MUST BE (MALE, FEMALE)}")
    private Gender gender;

    @NotNull(message = "VALIDATION.BIRTHDATE.NOT_NULL")
    @Pattern(regexp = "^(19\\d{2}|200[0-9]|201[0-6])-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$",
            message = "VALIDATION.BIRTHDATE.INVALID {Must be born before 2017 and valid date}")
    private String birthDate;

    public LocalDate getBirthDate() {
        return LocalDate.parse(this.birthDate);
    }
}