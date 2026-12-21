package br.com.pferreira.helpdesk;

import br.com.pferreira.helpdesk.ticket.Prioridade;
import br.com.pferreira.helpdesk.ticket.Status;
import br.com.pferreira.helpdesk.ticket.Ticket;
import br.com.pferreira.helpdesk.ticket.TransicaoInvalidaException;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Pedro Ferreira
 */

class TicketTest {

  private final Clock agora = Clock.fixed(Instant.parse("2026-12-18T10:00:00Z"), ZoneOffset.UTC);

  @Test
  void calcularPrazoSlapelaprioridade(){
    var ticket = new Ticket("Erro no login", Prioridade.CRITICA, agora);

    assertThat(ticket.getPrazoSla()).isEqualTo(Instant.parse("2026-12-18T12:00:00Z"));
  }

  @Test
  void naoPodeReabrirTicketResolvido(){
    var ticket = new Ticket("Erro no login", Prioridade.ALTA, agora);
    ticket.mudarStatus(Status.EM_ATENDIMENTO);
    ticket.mudarStatus(Status.RESOLVIDO);

    assertThatThrownBy(() -> ticket.mudarStatus(Status.ABERTO))
            .isInstanceOf(TransicaoInvalidaException.class);
  }

  @Test
  void naoPodePularDeAbertoParaResolvido(){
    var ticket = new Ticket("Erro no login", Prioridade.BAIXA, agora);

    assertThatThrownBy(() -> ticket.mudarStatus(Status.RESOLVIDO))
            .isInstanceOf(TransicaoInvalidaException.class);
  }

  @Test
  void detectaSlaEstourado(){
    var ticket = new Ticket("Erro no login", Prioridade.CRITICA, agora);
    var tresHorasDepois = Clock.fixed(Instant.parse("2026-12-18T13:00:00Z"), ZoneOffset.UTC);

    assertThat(ticket.estourouSla(tresHorasDepois)).isTrue();
  }

  @Test
  void ticketResolvidoNaoEstouraSla(){
    var ticket = new Ticket("Erro no login", Prioridade.CRITICA, agora);
    ticket.mudarStatus(Status.EM_ATENDIMENTO);
    ticket.mudarStatus(Status.RESOLVIDO);
    var muitoDepois = Clock.fixed(Instant.parse("2026-12-25T10:00:00Z"), ZoneOffset.UTC);

    assertThat(ticket.estourouSla(muitoDepois)).isFalse();
  }

}
