package br.com.pferreira.helpdesk.ticket;

/**
 * @author Pedro Ferreira
 */

public class TicketNaoEncotradoException extends RuntimeException {
  public TicketNaoEncotradoException(Long id) {
    super("Ticket não encotrado: " + id);
  }
}
