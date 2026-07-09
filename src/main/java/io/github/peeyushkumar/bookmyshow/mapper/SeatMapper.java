package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.response.SeatResponse;
import io.github.peeyushkumar.bookmyshow.entity.Seat;
import io.github.peeyushkumar.bookmyshow.repository.SeatRepository;
import org.springframework.stereotype.Component;

@Component
public class SeatMapper {

    public SeatResponse toResponse(Seat seat){
        return SeatResponse.builder()
                .id(seat.getId())
                .seatCode(seat.getSeatCode())
                .seatNumber(seat.getSeatNumber())
                .rowName(seat.getRowName())
                .seatNumber(seat.getSeatNumber())
                .build();
    }
}
