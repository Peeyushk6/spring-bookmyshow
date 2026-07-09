package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.cache.MovieCacheService;
import io.github.peeyushkumar.bookmyshow.common.exception.ResourceNotFoundException;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.mapper.MovieMapper;
import io.github.peeyushkumar.bookmyshow.entity.Movie;
import io.github.peeyushkumar.bookmyshow.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service

public class MovieService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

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

    private Movie getMovieOrThrow(Long movieId){
        return movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie", movieId));
    }

    /*
     * Create Movie
     **/
    @Transactional
    public MovieResponse createMovie(CreateMovieRequest createMovieRequest){
        Movie movie = movieMapper.toEntity(createMovieRequest);

        Movie savedMovie = movieRepository.save(movie);

        logger.info("Movie created successfully. movieId={}", savedMovie.getId());

        return movieMapper.toResponse(savedMovie);
    }

    /*
     * Get Movie By Id
     * Cache Aside Pattern
     **/
    @Transactional(readOnly = true)
    public MovieResponse getMovie(Long movieId){


        String db = jdbcTemplate.queryForObject(
                "SELECT DATABASE()",
                String.class
        );

        logger.info("Current DB={}", db);
        Optional<Movie> cachedMovie = movieCacheService.get(movieId);

        if(cachedMovie.isPresent()){
            logger.info("Cache HIT. movieId={}",movieId);
            return movieMapper.toResponse(cachedMovie.get());

        }

        logger.info("Cache MISS. Fetching from MYSQL. movieId={}",movieId);

        logger.info("Looking for movieId={}", movieId);
        logger.info("Movies in DB={}", movieRepository.findAll().size());

        Movie movie = getMovieOrThrow(movieId);

        movieCacheService.save(movie);
        return movieMapper.toResponse(movie);
    }

    /*
     * Get All Movies
     * */
    @Transactional(readOnly = true)
    public List<MovieResponse> getAllMovies(){
        List<Movie> movies = movieRepository.findAll();
        return movieMapper.toResponseList(movies);
    }
}
