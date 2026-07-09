package io.github.peeyushkumar.bookmyshow.entity;


import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import io.github.peeyushkumar.bookmyshow.enums.MovieGenre;
import io.github.peeyushkumar.bookmyshow.enums.MovieLanguage;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Integer durationInMinutes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovieGenre genre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovieLanguage language;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovieCertificate certificate;

    @Column(nullable = false)
    private LocalDate releaseDate;

    @Column(length = 500)
    private String posterUrl;

    @Column(length = 500)
    private String trailerUrl;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
