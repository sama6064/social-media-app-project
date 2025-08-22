package com.project.social_media_app.model;

import com.project.social_media_app.model.common.BaseEntity;
import com.project.social_media_app.model.common.Gender;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User extends BaseEntity implements UserDetails {
    @Id
    @SequenceGenerator(
            name = "user_id_seq",
            sequenceName = "user_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_id_seq")
    private Long id;

    @NaturalId
    @Column(unique = true, nullable = false)
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String bio;
    private LocalDate birthDate;
    private boolean isDeleted = false;
    private LocalDate deletionDate;

    @Transient
    private String fullName;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    private OtpToken otpToken;

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private UserImage userImage;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Post> posts = new ArrayList<>();

    // Comments that I did
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();

    // Likes that I did
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Like> likes = new ArrayList<>();

    // who I follow .....
    @OneToMany(mappedBy = "follower", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Follows> followingList = new ArrayList<>();

    // who follows me
    @OneToMany(mappedBy = "following", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Follows> followersList = new ArrayList<>();

    @OneToMany(mappedBy = "recipient", cascade = CascadeType.ALL)
    private List<Notification> receivedNotifications = new ArrayList<>();


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return new ArrayList<>();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    //    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL)
//    private List<Notification> sentNotifications = new ArrayList<>();
}
