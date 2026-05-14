package com.ie303.moviebooking.repository;
import com.ie303.moviebooking.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUserId(Long userId); // Needed for the Profile/Tickets page
}