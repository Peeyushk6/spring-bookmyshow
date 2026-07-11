package io.github.peeyushkumar.bookmyshow.controller;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.dto.update_request.UpdateMovieRequest;
import io.github.peeyushkumar.bookmyshow.service.MovieService;
import io.github.peeyushkumar.bookmyshow.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;
    private final ShowService showService;
    public MovieController(MovieService movieService, ShowService showService){
        this.movieService = movieService;
        this.showService = showService;
    }

    @PostMapping
    public MovieResponse createMovie(
            @Valid @RequestBody CreateMovieRequest request
    ){
        return movieService.createMovie(request);
    }

    @GetMapping("/{movieId}")
    public MovieResponse getMovie(
            @PathVariable Long movieId
    ){
        return movieService.getMovie(movieId);
    }

    @GetMapping
    public List<MovieResponse> getAllMovies(){
        return movieService.getAllMovies();
    }

    @PatchMapping("/{id}")
    public MovieResponse updateMovie(
            @PathVariable Long id,
            @RequestBody @Valid UpdateMovieRequest request
            ){
        return movieService.updateMovie(id, request);
    }
}
