package br.com.pferreira.helpdesk.ticket.dto;

import br.com.pferreira.helpdesk.ticket.Status;
import jakarta.validation.constraints.NotNull;

/**
 * @author Pedro Ferreira
 */

public record MudarStatusRequest (@NotNull Status status){}
