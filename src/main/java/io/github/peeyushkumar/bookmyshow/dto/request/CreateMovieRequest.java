package io.github.peeyushkumar.bookmyshow.dto.request;

import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import io.github.peeyushkumar.bookmyshow.enums.MovieGenre;
import io.github.peeyushkumar.bookmyshow.enums.MovieLanguage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateMovieRequest {

    @NotBlank(message = "Movie title is required.")
    private String title;

    @NotNull(message = "Movie duration is required.")
    private Integer durationInMinutes;

    @NotNull(message = "Language is required.")
    private MovieLanguage language;

    @NotNull(message = "Genre is required.")
    private MovieGenre genre;

    @NotNull(message = "Certificate is required.")
    private MovieCertificate certificate;

    @NotNull(message = "Release date is required.")
    private LocalDate releaseDate;

    private String description;

    private String posterUrl;

    private String trailerUrl;
}
