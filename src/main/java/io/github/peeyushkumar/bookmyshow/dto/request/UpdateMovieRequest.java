package io.github.peeyushkumar.bookmyshow.dto.request;

import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import io.github.peeyushkumar.bookmyshow.enums.MovieGenre;
import io.github.peeyushkumar.bookmyshow.enums.MovieLanguage;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateMovieRequest {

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
