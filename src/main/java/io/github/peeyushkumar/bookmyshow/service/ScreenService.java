package io.github.peeyushkumar.bookmyshow.service;

import io.github.peeyushkumar.bookmyshow.common.exception.ResourceNotFoundException;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateScreenRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ScreenResponse;
import io.github.peeyushkumar.bookmyshow.entity.Screen;
import io.github.peeyushkumar.bookmyshow.entity.Seat;
import io.github.peeyushkumar.bookmyshow.entity.Theatre;
import io.github.peeyushkumar.bookmyshow.enums.SeatType;
import io.github.peeyushkumar.bookmyshow.mapper.ScreenMapper;
import io.github.peeyushkumar.bookmyshow.repository.ScreenRepository;
import io.github.peeyushkumar.bookmyshow.repository.SeatRepository;
import io.github.peeyushkumar.bookmyshow.repository.TheatreRepository;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScreenService {

    private final Logger logger =
            LoggerFactory.getLogger(ScreenService.class);
    private final ScreenRepository screenRepository;
    private final ScreenMapper screenMapper;
    private final SeatRepository seatRepository;
    private final TheatreRepository theaterRepository;

    public ScreenService(ScreenRepository screenRepository, ScreenMapper screenMapper, SeatRepository seatRepository, TheatreRepository theaterRepository){
        this.screenRepository = screenRepository;
        this.screenMapper = screenMapper;
        this.seatRepository = seatRepository;
        this.theaterRepository = theaterRepository;
    }

    @Transactional
    public ScreenResponse createScreen(CreateScreenRequest screenRequest){

        Theatre theatre = getTheatreOrThrow(screenRequest.getTheatreId());

        Screen screen = screenMapper.toEntity(screenRequest);
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);
        List<Seat> seats = generateSeats(savedScreen);
        seatRepository.saveAll(seats);
        logger.info("Screen created successfully. screenId={}", savedScreen.getId());
        return screenMapper.toResponse(savedScreen);
    }

    private Theatre getTheatreOrThrow(Long theatreId){
        return theaterRepository.findById(theatreId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre", theatreId));
    }

    private List<Seat> generateSeats(Screen screen){
        int seatsPerRow = screen.getSeatsPerRow();
        int totalRows = screen.getTotalRows();

        List <Seat> seatList = new ArrayList<>();

        for(int i = 0 ; i< totalRows ; i++){
            char rowName = (char) ('A' + i);
            for (int j = 1; j <=  seatsPerRow; j++) {
                String seatCode = rowName + String.valueOf(j);
                Seat seat = Seat.builder()
                        .screen(screen)
                        .seatNumber(j)
                        .rowName(String.valueOf(rowName))
                        .seatCode(seatCode)
                        .seatType(SeatType.REGULAR)
                        .build();

                seatList.add(seat);
            }
        }

        return seatList;
    }
}
