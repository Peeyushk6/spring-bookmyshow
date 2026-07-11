package io.github.peeyushkumar.bookmyshow.dto.update_request;

import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import io.github.peeyushkumar.bookmyshow.enums.MovieGenre;
import io.github.peeyushkumar.bookmyshow.enums.MovieLanguage;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder

public class UpdateMovieRequest {

    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    @Positive(message = "Duration must be greater than 0")
    @Max(value = 1000, message = "Duration seems unrealistic")
    private Integer durationInMinutes;

    private MovieGenre genre;

    private MovieLanguage language;

    private MovieCertificate certificate;

    @Size(max = 1000, message = "Poster URL is too long")
    @Pattern(
            regexp = "^(https?://).+",
            message = "Poster URL must be a valid HTTP/HTTPS URL"
    )
    private String posterUrl;

    @Size(max = 1000, message = "Trailer URL is too long")
    @Pattern(
            regexp = "^(https?://).+",
            message = "Trailer URL must be a valid HTTP/HTTPS URL"
    )
    private String trailerUrl;

    private Boolean active;
}
