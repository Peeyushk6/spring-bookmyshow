package io.github.peeyushkumar.bookmyshow.mapper;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateMovieRequest;
import io.github.peeyushkumar.bookmyshow.dto.request.CreateShowRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ShowResponse;
import io.github.peeyushkumar.bookmyshow.entity.Movie;
import io.github.peeyushkumar.bookmyshow.entity.Screen;
import io.github.peeyushkumar.bookmyshow.entity.Show;
import io.github.peeyushkumar.bookmyshow.enums.MovieCertificate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ShowMapper {

    public Show toEntity(
            CreateShowRequest request,
            Movie movie,
            Screen screen,
            LocalDateTime endTime
    ) {
        return Show.builder()
                .movie(movie)
                .screen(screen)
                .startTime(request.getStartTime())
                .endTime(endTime)
                .build();
    }


    public ShowResponse toResponse(Show show) {

        return ShowResponse.builder()
                .id(show.getId())
                .movieId(show.getMovie().getId())
                .movieTitle(show.getMovie().getTitle())
                .screenId(show.getScreen().getId())
                .screenName(show.getScreen().getName())
                .startTime(show.getStartTime())
                .endTime(show.getEndTime())
                .build();

    }
}
