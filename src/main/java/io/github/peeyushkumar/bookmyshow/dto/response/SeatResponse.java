package io.github.peeyushkumar.bookmyshow.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SeatResponse {

    private Long id;

    private String seatCode;

    private String rowName;

    private Integer seatNumber;

}
