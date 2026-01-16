package org.example.qurankareem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ayahs")
public class Ayah {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", columnDefinition = "int UNSIGNED not null")
    private Long id;

    @NotNull
    @Column(name = "number", nullable = false)
    private Integer number;

    @NotNull
    @Lob
    @Column(name = "text", nullable = false)
    private String text;

    @NotNull
    @Column(name = "number_in_surah", nullable = false)
    private Integer numberInSurah;

    @NotNull
    @Column(name = "page", nullable = false)
    private Integer page;

    @NotNull
    @Column(name = "surah_id", nullable = false)
    private Integer surahId;

    @NotNull
    @Column(name = "hizb_id", nullable = false)
    private Integer hizbId;

    @NotNull
    @Column(name = "juz_id", nullable = false)
    private Integer juzId;

    @NotNull
    @Column(name = "sajda", nullable = false)
    private Boolean sajda = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "ayah")
    private Set<AyahEdition> ayahEditions = new LinkedHashSet<>();

}