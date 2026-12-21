package br.com.pferreira.helpdesk.ticket;

/**
 * @author Pedro Ferreira
 */

public class TransicaoInvalidaException extends RuntimeException {
  public TransicaoInvalidaException(Status de, Status para) {
    super("Transição inválida: " + de + " -> " + para);
  }
}
