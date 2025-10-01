package br.com.susfast.api.application;

public record LoginResponse(String token, String role, Long patientId, Long professionalId) {
}
