package io.github.peeyushkumar.bookmyshow.service;


import io.github.peeyushkumar.bookmyshow.dto.request.CreateTheatreRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.TheatreResponse;
import io.github.peeyushkumar.bookmyshow.entity.Theatre;
import io.github.peeyushkumar.bookmyshow.mapper.TheatreMapper;
import io.github.peeyushkumar.bookmyshow.repository.TheatreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final TheatreMapper theatreMapper;
    private static final Logger logger =
            LoggerFactory.getLogger(TheatreService.class);

    public TheatreService(TheatreRepository theatreRepository, TheatreMapper theatreMapper){
        this.theatreRepository = theatreRepository;
        this.theatreMapper = theatreMapper;
    }

    @Transactional
    public TheatreResponse createTheatre(CreateTheatreRequest request){
        Theatre theatre = theatreMapper.toEntity(request);

        Theatre savedTheatre = theatreRepository.save(theatre);

        logger.info(
                "Theatre created successfully. theatreId={}",
                savedTheatre.getId()
        );

        return theatreMapper.toResponse(savedTheatre);

    }
}
