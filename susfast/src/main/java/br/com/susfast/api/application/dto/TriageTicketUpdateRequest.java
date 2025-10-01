package br.com.susfast.api.application.dto;

import br.com.susfast.api.domain.model.TriageStatus;

public record TriageTicketUpdateRequest(
        TriageStatus status,
        Long facilityId
) {
}