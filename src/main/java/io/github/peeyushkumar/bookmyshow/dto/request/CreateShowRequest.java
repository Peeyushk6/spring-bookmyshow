package io.github.peeyushkumar.bookmyshow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CreateShowRequest {
    private long movieId;

    @NotBlank(message = "Start time is required")
    private String startTime;

    @Positive(message = "Price should be greater than 0")
    private double price;

    public CreateShowRequest(long movieId, String startTime, double price) {
        this.movieId = movieId;
        this.startTime = startTime;
        this.price = price;
    }

    public long getMovieId() {
        return movieId;
    }

    public void setMovieId(long movieId) {
        this.movieId = movieId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
