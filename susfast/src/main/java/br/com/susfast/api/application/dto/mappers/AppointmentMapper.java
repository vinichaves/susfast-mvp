package br.com.susfast.api.application.dto.mappers;

import br.com.susfast.api.application.dto.AppointmentResponse;
import br.com.susfast.api.domain.model.Appointment;

public final class AppointmentMapper {
    private AppointmentMapper() {
    }

    public static AppointmentResponse toResponse(Appointment a) {
        return AppointmentResponse.builder()
                .id(a.getId())
                .patientId(a.getPatient().getId())
                .professionalId(a.getProfessional().getId())
                .facilityId(a.getFacility().getId())
                .slotId(a.getSlot() != null ? a.getSlot().getId() : null)
                .triageTicketId(a.getTriageTicket() != null ? a.getTriageTicket().getId() : null)
                .scheduledAt(a.getScheduledAt())
                .endTs(a.getEndTs())
                .status(a.getStatus())
                .notes(a.getNotes())
                .build();
    }
}