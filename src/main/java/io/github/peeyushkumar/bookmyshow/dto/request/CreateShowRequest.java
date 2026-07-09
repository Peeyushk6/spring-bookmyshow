package io.github.peeyushkumar.bookmyshow.dto.request;



import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class CreateShowRequest {

    @NotNull
    private Long movieId;

    @NotNull
    private Long theatreId;

    @NotNull
    private Long screenId;

    @Future
    @NotNull
    private LocalDateTime startTime;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;

}
