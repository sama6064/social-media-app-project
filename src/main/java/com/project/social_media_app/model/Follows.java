package com.project.social_media_app.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(
        name = "follows",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"follower_id", "following_id"})
        }
)
public class Follows {

    @Id
    @SequenceGenerator(
            name = "follow_id_seq",
            sequenceName = "follow_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "follow_id_seq"
    )
    private Long id;


    // الشخص اللي بيعمل Follow
    @ManyToOne
    @JoinColumn(name = "follower_id", nullable = false)
    private User follower;

    // الشخص اللي بيتعمله Follow
    @ManyToOne
    @JoinColumn(name = "following_id", nullable = false)
    private User following;
}