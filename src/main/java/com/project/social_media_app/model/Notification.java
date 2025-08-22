package com.project.social_media_app.model;

import com.project.social_media_app.model.common.BaseEntity;
import com.project.social_media_app.model.common.NotificationType;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "notifications")
@EntityListeners(AuditingEntityListener.class)
public class Notification extends BaseEntity {

    @Id
    @SequenceGenerator(
            name = "notification_id_seq",
            sequenceName = "notification_id_seq",
            allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notification_id_seq")
    private Long id;

    // المستخدم اللي هيستلم الإشعار
    @ManyToOne
    @JoinColumn(name = "recipient_id", nullable = false)
    private User recipient;

    // المستخدم اللي سبب الإشعار (مثلاً اللي عمل Like أو Comment)
    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    // نوع الإشعار
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type; // FOLLOW, LIKE, COMMENT

    // رسالة الإشعار
    @Column(nullable = false)
    private String message;

    // هل الإشعار اتقرأ؟
    @Column(nullable = false)
    private boolean read = false;

    // لو الإشعار متعلق بـ Post
    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

}
