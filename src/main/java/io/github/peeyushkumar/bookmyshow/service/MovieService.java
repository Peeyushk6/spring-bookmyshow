package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.cache.MovieCacheService;
import io.github.peeyushkumar.bookmyshow.common.exception.ResourceNotFoundException;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.dto.update_request.UpdateMovieRequest;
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

    private static final Logger logger =
            LoggerFactory.getLogger(MovieService.class);

    private final MovieRepository movieRepository;
    private final MovieCacheService movieCacheService;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository,
                        MovieCacheService movieCacheService,
                        MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieCacheService = movieCacheService;
        this.movieMapper = movieMapper;
    }

    private Movie getMovieOrThrow(Long movieId) {
        return movieRepository.findById(movieId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Movie", movieId));
    }

    /*
     * Create Movie
     */
    @Transactional
    public MovieResponse createMovie(CreateMovieRequest createMovieRequest) {

        Movie movie = movieMapper.toEntity(createMovieRequest);

        Movie savedMovie = movieRepository.save(movie);

        logger.info("Movie created successfully. movieId={}", savedMovie.getId());

        return movieMapper.toResponse(savedMovie);
    }

    /*
     * Cache Aside Pattern
     */
    @Transactional(readOnly = true)
    public MovieResponse getMovie(Long movieId) {

        Optional<MovieResponse> cachedMovie =
                movieCacheService.get(movieId);

        if (cachedMovie.isPresent()) {
            logger.info("Returning movie from cache. movieId={}", movieId);
            return cachedMovie.get();
        }

        logger.info("Cache MISS. Fetching from MySQL. movieId={}", movieId);

        Movie movie = getMovieOrThrow(movieId);

        MovieResponse response = movieMapper.toResponse(movie);

        movieCacheService.save(response);

        return response;
    }

    /*
     * Get All Movies
     */
    @Transactional(readOnly = true)
    public List<MovieResponse> getAllMovies() {

        return movieMapper.toResponseList(
                movieRepository.findAll()
        );
    }

    /*
     * Update Movie
     */
    @Transactional
    public MovieResponse updateMovie(Long movieId,
                                     UpdateMovieRequest request) {

        Movie movie = getMovieOrThrow(movieId);

        movieMapper.updateMovie(request, movie);

        /*
         * save() is optional because Hibernate Dirty Checking
         * will automatically flush changes.
         */
        Movie updatedMovie = movieRepository.save(movie);

        /*
         * Cache Aside Pattern
         *
         * Update DB
         * ↓
         * Evict Cache
         * ↓
         * Next GET rebuilds cache
         */
        movieCacheService.evict(updatedMovie.getId());

        return movieMapper.toResponse(updatedMovie);
    }
}
