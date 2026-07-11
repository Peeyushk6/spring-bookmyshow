package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.dto.update_request.UpdateMovieRequest;
import io.github.peeyushkumar.bookmyshow.entity.Movie;
import org.hibernate.sql.Update;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MovieMapper {

    public Movie toEntity(CreateMovieRequest request) {

        return Movie.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .durationInMinutes(request.getDurationInMinutes())
                .genre(request.getGenre())
                .language(request.getLanguage())
                .certificate(request.getCertificate())
                .releaseDate(request.getReleaseDate())
                .posterUrl(request.getPosterUrl())
                .trailerUrl(request.getTrailerUrl())
                .build();
    }

    public MovieResponse toResponse(Movie movie) {

        return MovieResponse.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .durationInMinutes(movie.getDurationInMinutes())
                .genre(movie.getGenre())
                .language(movie.getLanguage())
                .certificate(movie.getCertificate())
                .releaseDate(movie.getReleaseDate())
                .posterUrl(movie.getPosterUrl())
                .trailerUrl(movie.getTrailerUrl())
                .active(movie.getActive())
                .build();
    }

    public List<MovieResponse> toResponseList(List<Movie> movieList){

        return movieList.stream()
                .map(this::toResponse)
                .toList();
    }

    public void updateMovie(UpdateMovieRequest request,
                            Movie movie) {

        if (request.getTitle() != null) {
            movie.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            movie.setDescription(request.getDescription());
        }

        if (request.getDurationInMinutes() != null) {
            movie.setDurationInMinutes(request.getDurationInMinutes());
        }

        if (request.getGenre() != null) {
            movie.setGenre(request.getGenre());
        }

        if (request.getLanguage() != null) {
            movie.setLanguage(request.getLanguage());
        }

        if (request.getCertificate() != null) {
            movie.setCertificate(request.getCertificate());
        }

        if (request.getPosterUrl() != null) {
            movie.setPosterUrl(request.getPosterUrl());
        }

        if (request.getTrailerUrl() != null) {
            movie.setTrailerUrl(request.getTrailerUrl());
        }

        if (request.getActive() != null) {
            movie.setActive(request.getActive());
        }
    }
}
