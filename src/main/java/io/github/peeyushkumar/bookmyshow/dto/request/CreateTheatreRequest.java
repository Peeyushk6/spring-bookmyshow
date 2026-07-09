package io.github.peeyushkumar.bookmyshow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTheatreRequest {

    @NotBlank(message = "Theatre name is required.")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Address is required.")
    @Size(max = 255)
    private String address;

}
