package br.com.susfast.api.application.dto;

import br.com.susfast.api.domain.model.Priority;
import br.com.susfast.api.domain.model.TriageStatus;

import java.time.LocalDateTime;

public record TriageTicketResponse(
        Long id,
        Long patientId,
        Long facilityId,
        String facilityName,
        Priority priority,
        Integer score,
        TriageStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
