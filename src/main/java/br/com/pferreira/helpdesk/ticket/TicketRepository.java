package br.com.pferreira.helpdesk.ticket;

import org.springframework.data.jpa.mapping.JpaPersistentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author Pedro Ferreira
 */

public interface TicketRepository extends JpaRepository<Ticket, Long> {

  List<Ticket> findByStatus(Status status);
}
