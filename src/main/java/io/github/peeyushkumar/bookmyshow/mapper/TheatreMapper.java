package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateTheatreRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.TheatreResponse;
import io.github.peeyushkumar.bookmyshow.entity.Theatre;
import org.springframework.stereotype.Component;

@Component
public class TheatreMapper {

    public Theatre toEntity(CreateTheatreRequest request) {

        return Theatre.builder()
                .name(request.getName())
                .address(request.getAddress())
                .build();
    }

    public TheatreResponse toResponse(Theatre theatre) {

        return TheatreResponse.builder()
                .id(theatre.getId())
                .name(theatre.getName())
                .address(theatre.getAddress())
                .build();
    }
}
