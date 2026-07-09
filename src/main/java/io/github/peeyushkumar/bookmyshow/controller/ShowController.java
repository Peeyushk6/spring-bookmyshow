package io.github.peeyushkumar.bookmyshow.controller;

import io.github.peeyushkumar.bookmyshow.dto.request.CreateShowRequest;
import io.github.peeyushkumar.bookmyshow.dto.response.ShowResponse;
import io.github.peeyushkumar.bookmyshow.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService){
        this.showService = showService;
    }

    @PostMapping
    public ResponseEntity<ShowResponse> createShow(
            @Valid @RequestBody CreateShowRequest request
            ){

        ShowResponse response = showService.createShow(request);

//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(response);

        URI location =
                URI.create("/shows/" + response.getId());

        return ResponseEntity
                .created(location)
                .body(response);
    }

}
