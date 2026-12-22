package br.com.pferreira.helpdesk.ticket;

import br.com.pferreira.helpdesk.ticket.dto.MudarStatusRequest;
import br.com.pferreira.helpdesk.ticket.dto.TicketRequest;
import br.com.pferreira.helpdesk.ticket.dto.TicketResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Pedro Ferreira
 */

@RestController
@RequestMapping("/tickets")
public class TicketController {

  private final TicketService ticketService;

  public TicketController(TicketService ticketService){
    this.ticketService = ticketService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TicketResponse criarTicket(@Valid @RequestBody TicketRequest request){
    return TicketResponse.converteEntidadeParaResponse(ticketService.criar(request));
  }

  @GetMapping
  public List<TicketResponse> listar(@RequestParam(required = false) Status status){
    return ticketService.listar(status).stream()
            .map(TicketResponse::converteEntidadeParaResponse)
            .toList();
  }

  @PatchMapping("/{id}/status")
  public TicketResponse mudarStatus(@PathVariable Long id,
                                    @Valid @RequestBody MudarStatusRequest request){
    return TicketResponse.converteEntidadeParaResponse(ticketService.mudarStatus(id, request.status()));
  }
}
