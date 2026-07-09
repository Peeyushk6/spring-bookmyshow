package io.github.peeyushkumar.bookmyshow.dto.response;


import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import io.github.peeyushkumar.bookmyshow.enums.MovieGenre;
import io.github.peeyushkumar.bookmyshow.enums.MovieLanguage;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class MovieResponse {

    private Long id;

    private String title;

    private String description;

    private Integer durationInMinutes;

    private MovieGenre genre;

    private MovieLanguage language;

    private MovieCertificate certificate;

    private LocalDate releaseDate;

    private String posterUrl;

    private String trailerUrl;

    private Boolean active;

}
