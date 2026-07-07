package io.github.peeyushkumar.bookmyshow.repository;

import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovie(Movie movie);

    @Query("""
SELECT s
FROM Show s
JOIN FETCH s.movie
""")
    List<Show> findAllWithMovie();
    List<Show> findByMovie_Title(String title);
    List<Show> findByMovie_TitleContainingAndPriceGreaterThan(
            String title,
            double price
    );}
