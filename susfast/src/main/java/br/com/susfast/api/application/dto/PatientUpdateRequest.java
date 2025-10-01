package br.com.susfast.api.application.dto;

public record PatientUpdateRequest(
        String name, String email, String phone
) {
}
