package br.com.pferreira.helpdesk.ticket;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Clock;
import java.time.Instant;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "tickets")
@Getter
public class Ticket {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 150)
  private String titulo;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private Prioridade prioridade;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private  Status status = Status.ABERTO;

  @Column(name = "criado_em", nullable = false)
  private Instant criadoEm;

  @Column(name = "prazo_sla", nullable = false)
  private Instant prazoSla;

  protected Ticket(){}

  public Ticket(String titulo, Prioridade prioridade, Clock clock){
    this.titulo = titulo;
    this.prioridade = prioridade;
    this.criadoEm = Instant.now(clock);
    this.prazoSla = criadoEm.plus(prioridade.getPrazoSla());
  }

  public void mudarStatus(Status novo){
    if(!status.podeIrPara(novo)){
      throw new TransicaoInvalidaException(status, novo);
    }
    this.status = novo;
  }

  public boolean estourouSla(Clock clock){
    return status != Status.RESOLVIDO && Instant.now(clock).isAfter(prazoSla);
  }
}
