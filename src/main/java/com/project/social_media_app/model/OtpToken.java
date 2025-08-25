package com.project.social_media_app.model;

import com.project.social_media_app.model.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class OtpToken extends BaseEntity {
    @Id
    @SequenceGenerator(
            name = "otp_id_seq",
            sequenceName = "otp_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "otp_id_seq"
    )
    private Long id;
    private String token;
    private LocalDateTime expiresAt;
    private boolean used = false;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @PrePersist
    protected void onPrePersist() {
        if (this.expiresAt == null) {
            this.expiresAt = LocalDateTime.now().plusMinutes(5);
        }
    }
    @PreUpdate
    protected void onPreUpdate() {
        this.expiresAt = LocalDateTime.now().plusMinutes(5);
    }

    public boolean isValid() {
        return !used && LocalDateTime.now().isBefore(expiresAt);
    }


    public void markAsUsed() {
        this.used = true;
    }

}
