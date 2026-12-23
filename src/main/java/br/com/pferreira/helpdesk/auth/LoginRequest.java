package br.com.pferreira.helpdesk.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Pedro Ferreira
 */

public record LoginRequest(@NotBlank String email, @NotBlank String senha) {}
