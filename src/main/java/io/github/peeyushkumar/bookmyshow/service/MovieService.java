package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.repository.MovieRepository;
import io.github.peeyushkumar.bookmyshow.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }
    public List<Movie> findAllMovies(){
        return movieRepository.findAll();
    }

    public MovieResponse createMovie(CreateMovieRequest movieRequest){
        Movie movie = new Movie(movieRequest.getTitle(),movieRequest.getDescription(),movieRequest.getReleaseDate());
        Movie savedMovie = movieRepository.save(movie);
        MovieResponse movieResponse = new MovieResponse();
        movieResponse.setDescription(savedMovie.getDescription());
        movieResponse.setReleaseDate(savedMovie.getReleaseDate());
        movieResponse.setTitle(savedMovie.getTitle());
        return movieResponse;
    }



//    @Transactional - true when there
    public Movie testPersistenceContext(long movieId) {
        return movieRepository.findById(movieId).orElseThrow();
//        Movie movie2 = movieRepository.findById(movieId).orElseThrow();

//        System.out.println("-------------------"+ (movie1 == movie2)); //true when enables ot else false

        /*
        * Spring Boot enables something by default

          Unless you've disabled it, Spring Boot has:

          spring.jpa.open-in-view=true

          This keeps one EntityManager open for the entire HTTP request.*/
    }
}
