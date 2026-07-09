package io.github.peeyushkumar.bookmyshow.entity;

import io.github.peeyushkumar.bookmyshow.enums.SeatType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "seats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_screen_seat_code",
                        columnNames = {
                                "screen_id",
                                "row_name",
                                "seat_number"
                        })
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat extends BaseEntity{

    @Column(name="seat_code", nullable = false, length = 10)
    private String seatCode;

    @Column(name="row_name", nullable = false, length = 10)
    private String rowName;

    @Column(name="seat_number", nullable = false, length = 10)
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatType seatType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="screen_id", nullable = false)
    private Screen screen;

}
