package br.com.susfast.api.application.dto;

public record AppointmentCreateRequest(
        Long patientId,
        Long professionalId,
        Long facilityId,
        Long scheduleSlotId,
        Long triageTicketId,
        String reason
) {}
