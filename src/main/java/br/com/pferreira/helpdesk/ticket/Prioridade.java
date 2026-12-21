package br.com.pferreira.helpdesk.ticket;

import java.time.Duration;

/**
 * @author Pedro Ferreira
 */

public enum Prioridade {

  CRITICA(Duration.ofHours(2)),
  ALTA(Duration.ofHours(8)),
  MEDIA(Duration.ofHours(24)),
  BAIXA(Duration.ofHours(72));

  private final Duration prazoSla;

  Prioridade(Duration prazoSla){this.prazoSla = prazoSla;}

  public Duration getPrazoSla(){return prazoSla;}


}
