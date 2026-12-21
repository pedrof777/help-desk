package br.com.pferreira.helpdesk.ticket.dto;

import br.com.pferreira.helpdesk.ticket.Prioridade;
import br.com.pferreira.helpdesk.ticket.Status;
import br.com.pferreira.helpdesk.ticket.Ticket;

import java.time.Instant;

/**
 * @author Pedro Ferreira
 */

public record TicketResponse(
        Long id, String titulo, Prioridade prioridade,
        Status status, Instant criadoEm, Instant prazoSla
) {
  public static TicketResponse converteEntidadeParaResponse(Ticket ticket){
    return new TicketResponse(ticket.getId(), ticket.getTitulo(), ticket.getPrioridade(),
            ticket.getStatus(), ticket.getCriadoEm(), ticket.getPrazoSla());
  }
}
