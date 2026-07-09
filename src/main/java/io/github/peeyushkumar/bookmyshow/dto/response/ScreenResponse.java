package io.github.peeyushkumar.bookmyshow.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class ScreenResponse {

    private Long id;

    private String name;

    private Integer totalSeats;

}
