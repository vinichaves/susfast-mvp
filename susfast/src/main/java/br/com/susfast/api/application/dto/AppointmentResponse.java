package br.com.susfast.api.application.dto;

import br.com.susfast.api.domain.model.AppointmentStatus;
import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponse {
    private Long id;
    private Long patientId;
    private Long professionalId;
    private Long facilityId;
    private Long slotId;
    private Long triageTicketId;
    private OffsetDateTime scheduledAt;
    private OffsetDateTime endTs;
    private AppointmentStatus status;
    private String notes;
}