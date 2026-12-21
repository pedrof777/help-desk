package br.com.pferreira.helpdesk.ticket.dto;

import br.com.pferreira.helpdesk.ticket.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * @author Pedro Ferreira
 */

public record TicketRequest (
        @NotBlank @Size(max = 150) String titulo,
        @NotNull Prioridade prioridade
){}
