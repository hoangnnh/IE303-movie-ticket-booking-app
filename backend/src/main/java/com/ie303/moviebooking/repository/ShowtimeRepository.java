package com.ie303.moviebooking.repository;
import com.ie303.moviebooking.model.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    List<Showtime> findByMovieId(Long movieId); // Needed for Movie Details page
}