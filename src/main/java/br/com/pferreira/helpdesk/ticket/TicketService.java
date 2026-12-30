package br.com.pferreira.helpdesk.ticket;

import br.com.pferreira.helpdesk.ticket.dto.TicketRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.List;

/**
 * @author Pedro Ferreira
 */

@Service
public class TicketService {

  private final TicketRepository ticketRepository;
  private final Clock clock;

  public TicketService(TicketRepository ticketRepository, Clock clock){
    this.ticketRepository = ticketRepository;
    this.clock = clock;
  }

  @Transactional
  public Ticket criar(TicketRequest request){
    var ticket = new Ticket(request.titulo(), request.prioridade(), clock);
    return ticketRepository.save(ticket);
  }

  @Transactional(readOnly = true)
  public List<Ticket> listar(Status status){
    if (status == null){
      return ticketRepository.findAll(Sort.by("id"));
    }
    return ticketRepository.findByStatusOrderById(status);
  }

  @Transactional
  public Ticket mudarStatus(Long id, Status novoStatus){
    var ticket = ticketRepository.findById(id)
            .orElseThrow(() -> new TicketNaoEncotradoException(id));
    ticket.mudarStatus(novoStatus);
    return ticket;
  }
}
