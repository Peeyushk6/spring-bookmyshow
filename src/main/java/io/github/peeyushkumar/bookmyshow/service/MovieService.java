package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.cache.MovieCacheService;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.exception.MovieNotFoundException;
import io.github.peeyushkumar.bookmyshow.mapper.MovieMapper;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private static final Logger logger =
            LoggerFactory.getLogger(MovieService.class);
    private final MovieRepository movieRepository;
    private final MovieCacheService movieCacheService;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository,
                        MovieCacheService movieCacheService,
                        MovieMapper movieMapper){
        this.movieCacheService = movieCacheService;
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    /*
    * Create Movie
    **/
    public MovieResponse createMovie(CreateMovieRequest createMovieRequest){
        Movie movie = movieMapper.toEntity(createMovieRequest);

        Movie savedMovie = movieRepository.save(movie);

        logger.info("Movie create successfully. movieId={}",savedMovie.getId());

        return movieMapper.toResponse(savedMovie);
    }

    /*
    * Get Movie By Id
    * Cache Aside Pattern
    **/
    public MovieResponse getMovie(Long movieId){
        Optional<Movie> cachedMovie = movieCacheService.get(movieId);

        if(cachedMovie.isPresent()){
            logger.info("Cache HIT. movieId={}",movieId);
            return movieMapper.toResponse(cachedMovie.get());

        }

        logger.info("Cache MISS. Fetching from MYSQL. movieId={}",movieId);

        Movie movie = movieRepository
                .findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException(movieId));

        movieCacheService.save(movie);
        return movieMapper.toResponse(movie);
    }

    /*
    * Get All Movies
    * */
    public List<MovieResponse> getAllMovies(){
        List<Movie> movies = movieRepository.findAll();
        return movieMapper.toResponseList(movies);
    }

}