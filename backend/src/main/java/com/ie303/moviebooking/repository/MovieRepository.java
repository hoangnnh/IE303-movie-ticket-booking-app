package com.ie303.moviebooking.repository;
import com.ie303.moviebooking.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MovieRepository extends JpaRepository<Movie, Long> {}