package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.response.ShowSeatResponse;
import io.github.peeyushkumar.bookmyshow.entity.ShowSeat;
import org.springframework.stereotype.Component;

@Component
public class ShowSeatMapper {

    public ShowSeatResponse toResponse(ShowSeat showSeat){

        return ShowSeatResponse.builder()
                .id(showSeat.getId())
                .seatCode(showSeat.getSeat().getSeatCode())
                .rowName(showSeat.getSeat().getRowName())
                .seatNumber(showSeat.getSeat().getSeatNumber())
                .price(showSeat.getPrice())
                .status(showSeat.getStatus())
                .build();
    }

}
