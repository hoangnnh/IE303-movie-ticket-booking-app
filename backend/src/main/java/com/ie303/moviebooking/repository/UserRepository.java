package com.ie303.moviebooking.repository;
import com.ie303.moviebooking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username); // We'll need this for login
}