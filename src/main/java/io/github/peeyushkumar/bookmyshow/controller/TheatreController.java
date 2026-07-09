package io.github.peeyushkumar.bookmyshow.controller;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateTheatreRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.TheatreResponse;
import io.github.peeyushkumar.bookmyshow.service.TheatreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService){
        this.theatreService = theatreService;
    }

    @PostMapping
    public ResponseEntity<TheatreResponse> createTheatre(
            @Valid @RequestBody CreateTheatreRequest request
            ){

        TheatreResponse response = theatreService.createTheatre(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
