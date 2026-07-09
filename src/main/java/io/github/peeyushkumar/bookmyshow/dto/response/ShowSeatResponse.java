package io.github.peeyushkumar.bookmyshow.dto.response;

import io.github.peeyushkumar.bookmyshow.enums.SeatStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class ShowSeatResponse {

    private Long id;

    private String seatCode;

    private String rowName;

    private Integer seatNumber;

    private BigDecimal price;

    private SeatStatus status;

}
