package br.com.pferreira.helpdesk.ticket;

/**
 * @author Pedro Ferreira
 */

public enum Status {
  ABERTO, EM_ATENDIMENTO, RESOLVIDO;

  public boolean podeIrPara(Status destino){
    return switch (this) {
      case ABERTO -> destino == EM_ATENDIMENTO;
      case EM_ATENDIMENTO -> destino == RESOLVIDO ||  destino == ABERTO;
      case RESOLVIDO -> false;
    };
  }
}
