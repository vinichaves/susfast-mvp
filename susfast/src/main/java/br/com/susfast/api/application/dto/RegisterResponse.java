package br.com.susfast.api.application.dto;

public record RegisterResponse(String username, String role,
                               Long patientId, Long professionalId,
                               String token) {
}