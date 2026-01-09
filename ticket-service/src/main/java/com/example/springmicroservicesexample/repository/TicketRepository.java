package com.example.springmicroservicesexample.repository;

import com.example.springmicroservicesexample.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
