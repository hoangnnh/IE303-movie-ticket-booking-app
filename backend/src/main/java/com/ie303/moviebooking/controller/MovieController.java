package com.ie303.moviebooking.controller;

import com.ie303.moviebooking.model.Movie;
import com.ie303.moviebooking.model.Showtime;
import com.ie303.moviebooking.repository.MovieRepository;
import com.ie303.moviebooking.repository.ShowtimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MovieController {

    // Spring automatically injects our database repositories here
    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    // Endpoint 1: Get all movies for the Home Page
    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // Endpoint 2: Get a single movie's details
    @GetMapping("/movies/{id}")
    public Movie getMovieById(@PathVariable Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    // Endpoint 3: Get available showtimes for a specific movie
    @GetMapping("/showtimes/movie/{movieId}")
    public List<Showtime> getShowtimesByMovie(@PathVariable Long movieId) {
        return showtimeRepository.findByMovieId(movieId);
    }
}