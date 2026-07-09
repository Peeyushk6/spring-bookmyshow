package io.github.peeyushkumar.bookmyshow.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class TheatreResponse {

    private Long id;

    private String name;

    private String address;

}
