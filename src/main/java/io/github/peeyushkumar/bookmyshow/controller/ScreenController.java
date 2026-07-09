package io.github.peeyushkumar.bookmyshow.controller;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateScreenRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ScreenResponse;
import io.github.peeyushkumar.bookmyshow.entity.Screen;
import io.github.peeyushkumar.bookmyshow.repository.ScreenRepository;
import io.github.peeyushkumar.bookmyshow.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService){
        this.screenService = screenService;
    }

    @PostMapping
    public ResponseEntity<ScreenResponse> createScreen(
            @Valid @RequestBody CreateScreenRequest request
            ){
        ScreenResponse screenResponse = screenService.createScreen(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(screenResponse);
    }
}
