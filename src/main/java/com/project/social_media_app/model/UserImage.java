package com.project.social_media_app.model;

import com.project.social_media_app.model.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Blob;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class UserImage extends BaseEntity {
    @Id
    @SequenceGenerator(
            name = "image_id_seq",
            sequenceName = "image_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "image_id_seq")
    private Long id;
    private String fileName;
    private String fileType;
    private String downloadUrl;

    @Lob
    private Blob image;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
