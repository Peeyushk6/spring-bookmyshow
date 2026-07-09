package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateScreenRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ScreenResponse;
import io.github.peeyushkumar.bookmyshow.entity.Screen;
import org.springframework.stereotype.Component;

@Component
public class ScreenMapper {

    public Screen toEntity(CreateScreenRequest request){

        return Screen.builder()
                .name(request.getName())
                .seatsPerRow(request.getSeatsPerRow())
                .totalRows(request.getTotalRows())
                .build();
    }

    public ScreenResponse toResponse(Screen screen){

        return ScreenResponse.builder()
                .id(screen.getId())
                .name(screen.getName())
                .build();
    }

}
