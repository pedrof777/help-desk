package br.com.pferreira.helpdesk.config;

import br.com.pferreira.helpdesk.ticket.TicketNaoEncotradoException;
import br.com.pferreira.helpdesk.ticket.TransicaoInvalidaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Pedro Ferreira
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(TransicaoInvalidaException.class)
  ResponseEntity<String> transicaoInvalida(TransicaoInvalidaException e){
    return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
  }

  @ExceptionHandler(TicketNaoEncotradoException.class)
  ResponseEntity<String> ticketNaoEncontrado(TicketNaoEncotradoException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
  }
}
