package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MovieMapper {
    /**
     * Request DTO -> Entity
     */
    public Movie toEntity(CreateMovieRequest request) {

        Movie movie = new Movie();

        movie.setTitle(request.getTitle());
        movie.setDescription(request.getDescription());
        movie.setDurationInMinutes(request.getDurationInMinutes());
        movie.setGenre(request.getGenre());
        movie.setLanguage(request.getLanguage());
        movie.setCertificate(request.getCertificate());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setPosterUrl(request.getPosterUrl());
        movie.setTrailerUrl(request.getTrailerUrl());

        // New movie hasn't received ratings yet
        movie.setRating(null);

        // Every newly created movie is active
        movie.setActive(true);

        return movie;
    }

    /**
     * Entity -> Response DTO
     */
    public MovieResponse toResponse(Movie movie) {

        MovieResponse response = new MovieResponse();

        response.setId(movie.getId());
        response.setTitle(movie.getTitle());
        response.setDescription(movie.getDescription());
        response.setDurationInMinutes(movie.getDurationInMinutes());
        response.setGenre(movie.getGenre());
        response.setLanguage(movie.getLanguage());
        response.setCertificate(movie.getCertificate());
        response.setReleaseDate(movie.getReleaseDate());
        response.setPosterUrl(movie.getPosterUrl());
        response.setTrailerUrl(movie.getTrailerUrl());
        response.setRating(movie.getRating());
        response.setActive(movie.getActive());

        return response;
    }

    public List<MovieResponse> toResponseList(List<Movie> movies){
        return movies
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
