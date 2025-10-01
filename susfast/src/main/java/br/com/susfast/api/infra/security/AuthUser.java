package br.com.susfast.api.infra.security;

public record AuthUser(String username, String passwordHash, String role, Long patientId, Long professionalId) {
}
