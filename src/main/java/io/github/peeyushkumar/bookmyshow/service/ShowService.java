package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.common.exception.BusinessException;
import io.github.peeyushkumar.bookmyshow.common.exception.ResourceNotFoundException;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateShowRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ShowResponse;
import io.github.peeyushkumar.bookmyshow.entity.*;
import io.github.peeyushkumar.bookmyshow.enums.SeatStatus;
import io.github.peeyushkumar.bookmyshow.mapper.ShowMapper;
import io.github.peeyushkumar.bookmyshow.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service()
public class ShowService {
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;
    private final ShowMapper showMapper;
    private final ShowSeatRepository showSeatRepository;
    private final SeatRepository seatRepository;
    private static final Logger logger =
            LoggerFactory.getLogger(ShowService.class);

    public ShowService(MovieRepository movieRepository, ShowRepository showRepository,
    TheatreRepository theatreRepository, ScreenRepository screenRepository,
                       ShowMapper showMapper, ShowSeatRepository showSeatRepository,
                       SeatRepository seatRepository
    )
    {
        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
        this.theatreRepository = theatreRepository;
        this.screenRepository = screenRepository;
        this.showMapper = showMapper;
        this.showSeatRepository = showSeatRepository;
        this.seatRepository = seatRepository;
    }

    @Transactional
    public ShowResponse createShow(CreateShowRequest showRequest){

        Movie movie = getMovieOrThrow(showRequest.getMovieId());

        Theatre theatre = getTheatreOrThrow(showRequest.getTheatreId());

        Screen screen = getScreenOrThrow(showRequest.getScreenId());

        LocalDateTime endTime = calculateEndTime(showRequest.getStartTime(),movie);

        //how do we apply future in this or put the concept of await as this is a db call
        validateScreenOwnership(theatre, screen);

        //how do we apply future in this or put the concept of await as this is a db call
        validateScreenAvailability(screen, showRequest.getStartTime(), endTime);

        Show show = createAndSaveShow(showRequest, movie, screen, endTime);

        List<Seat> seats = getSeatsForScreen(screen);

        if (seats.isEmpty()) {
            throw new BusinessException(
                    "Screen has no seats configured."
            );
        }

        List<ShowSeat> showSeats = generateShowSeats(show, seats, showRequest.getPrice());

        logger.info(
                "Show created successfully. showId={}, screenId={}, movieId={}",
                show.getId(),
                screen.getId(),
                movie.getId()
        );

        saveShowSeats(showSeats);

        return showMapper.toResponse(show);

    }

    private LocalDateTime calculateEndTime(LocalDateTime startTime, Movie movie){
        return startTime.plusMinutes(movie.getDurationInMinutes());
    }


    private void validateScreenOwnership(Theatre theatre, Screen screen){
        if(!theatre.getId().equals(screen.getTheatre().getId())){
            throw new BusinessException("Screen exist to different Theatre");
        }

    }

    private void validateScreenAvailability(Screen screen, LocalDateTime startTime, LocalDateTime endTime){
        boolean screenOccupied = this.showRepository.existsOverlappingShow(screen.getId(), startTime, endTime);
        if(screenOccupied){
            throw new BusinessException("Show is already occupied for this slot. Please select a different slot to book a show for this Theatre screen!");
        }
    }


    private Show createAndSaveShow(CreateShowRequest showRequest, Movie movie, Screen screen, LocalDateTime endTime){
        Show show = showMapper.toEntity(showRequest, movie, screen, endTime);
        return this.showRepository.save(show);
    }

    private List<Seat> getSeatsForScreen(Screen screen){
        return this.seatRepository.findByScreenId(screen.getId());
    }

    private List<ShowSeat> generateShowSeats(Show show, List<Seat> seats, BigDecimal price){
        List<ShowSeat> showSeats = new ArrayList<>();

        for (Seat seat: seats){
            ShowSeat showSeat = ShowSeat.builder()
                    .status(SeatStatus.AVAILABLE)
                    .price(price)
                    .version(0L)
                    .seat(seat)
                    .show(show)
                    .build();

            showSeats.add(showSeat);

        }

        return showSeats;
    };

    private void saveShowSeats(List<ShowSeat> showSeat){
        this.showSeatRepository.saveAll(showSeat);
    }

    private Movie getMovieOrThrow(Long movieId){
        return this.movieRepository.findById(movieId)
                .orElseThrow( () ->
                         new ResourceNotFoundException("Movie",movieId)
                );
    }

    private Theatre getTheatreOrThrow(Long theatreId){
        return this.theatreRepository.findById(theatreId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre", theatreId)
                );
    }

    private Screen getScreenOrThrow(Long screenId){
        return this.screenRepository.findById(screenId)
                .orElseThrow( () ->
                        new ResourceNotFoundException("Screen", screenId)
                );
    }

}
