package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(String username,
                              String password,
                              String role,           // "PROFESSIONAL", "PATIENT", ...
                              Long patientId,
                              Long professionalId) {
}