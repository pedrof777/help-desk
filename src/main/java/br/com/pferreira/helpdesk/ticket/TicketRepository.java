package br.com.pferreira.helpdesk.ticket;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author Pedro Ferreira
 */

public interface TicketRepository extends JpaRepository<Ticket, Long> {

  List<Ticket> findByStatusOrderById(Status status);
}
