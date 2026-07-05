package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateShowRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ShowResponse;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.model.Show;
import io.github.peeyushkumar.bookmyshow.repository.MovieRepository;
import io.github.peeyushkumar.bookmyshow.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service()
public class ShowService {
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;

    public ShowService(MovieRepository movieRepository, ShowRepository showRepository)
    {
        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
    }

    public ShowResponse createShow(CreateShowRequest createShowRequest){
        Movie movie = movieRepository.findById(createShowRequest.getMovieId())
                .orElseThrow(()-> new RuntimeException("Movie doesn't exists...!"));
        Show newShow = new Show(movie,createShowRequest.getStartTime(),createShowRequest.getPrice());
        Show show = showRepository.save(newShow);
        ShowResponse showResponse = new ShowResponse();
        showResponse.setPrice(show.getPrice());
        showResponse.setStartTime(show.getStartTime());
        showResponse.setTitle(show.getMovie().getTitle());

        return showResponse;
    }

    public List<ShowResponse> getShowsByMovie(long movieId){
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie doesn't exists...!"));
        List<Show> shows = showRepository.findByMovie(movie);

        List<ShowResponse> showResponses = new ArrayList<>();

        for(Show show : shows){
            ShowResponse response = new ShowResponse();
            response.setTitle(show.getMovie().getTitle());
            response.setStartTime(show.getStartTime());
            response.setPrice(show.getPrice());

            showResponses.add(response);
        }

        return showResponses;

    }

    public void testPersistenceContext(long movieId) {
        List<Show> shows = showRepository.findAllWithMovie();
        System.out.println("-------------------------------");

        for (Show show : shows){
            System.out.println(show.getMovie().getTitle());
            System.out.println("---------------+++++++++++++");

        }
    }
}
