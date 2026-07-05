package io.github.peeyushkumar.bookmyshow.controller;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateShowRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.dto.response.ShowResponse;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.service.MovieService;
import io.github.peeyushkumar.bookmyshow.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovieController {
    private final MovieService movieService;
    private final ShowService showService;
    public MovieController(MovieService movieService, ShowService showService){
        this.movieService = movieService;
        this.showService = showService;
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies(){
        return movieService.findAllMovies();
    }

    @PostMapping("/movies")
    public MovieResponse createMovie(@Valid @RequestBody CreateMovieRequest request){
        return movieService.createMovie(request);
    }

    @PostMapping("/shows")
    public ShowResponse createShow(@Valid @RequestBody CreateShowRequest createShowRequest){
        return showService.createShow(createShowRequest);
    }

    @GetMapping("/movies/{movieId}/shows")
    public List<ShowResponse> getShows(@PathVariable("movieId") long movieId){
        return showService.getShowsByMovie(movieId);
    }

    @GetMapping("/persistence/{movieId}")
    public Movie testPersistence(@PathVariable("movieId") long movieId){
        return movieService.testPersistenceContext(movieId);
    }
}
