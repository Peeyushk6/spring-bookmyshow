package io.github.peeyushkumar.bookmyshow.dto.request;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateScreenRequest {

    @NotBlank(message = "Screen name is required.")
    private String name;

    @NotNull(message = "Theatre id is required.")
    private Long theatreId;

    @NotNull(message = "Total rows is required.")
    @Min(value = 1, message = "Total rows must be greater than 0.")
    private Integer totalRows;

    @NotNull(message = "Seats per row is required.")
    @Min(value = 1, message = "Seats per row must be greater than 0.")
    private Integer seatsPerRow;

}
