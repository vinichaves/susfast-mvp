package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record TriageTicketCreateRequest(
        @NotNull Long patientId,
        @NotNull Long preferredFacilityId,
        @NotNull Map<String, Object> symptoms) {
}