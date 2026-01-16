package org.example.qurankareem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "surahs")
@NoArgsConstructor
@AllArgsConstructor
public class Surah {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", columnDefinition = "int UNSIGNED not null")
    private Long id;

    @NotNull
    @Column(name = "number", nullable = false)
    private Integer number;

    @Size(max = 255)
    @NotNull
    @Column(name = "name_ar", nullable = false)
    private String nameAr;

    @Size(max = 255)
    @NotNull
    @Column(name = "name_en", nullable = false)
    private String nameEn;

    @Size(max = 255)
    @NotNull
    @Column(name = "name_en_translation", nullable = false)
    private String nameEnTranslation;

    @Size(max = 255)
    @NotNull
    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    public Surah(Integer number, String nameAr, String nameEn, String nameEnTranslation, String type) {
        this.number = number;
        this.nameAr = nameAr;
        this.nameEn = nameEn;
        this.nameEnTranslation = nameEnTranslation;
        this.type = type;
    }
}