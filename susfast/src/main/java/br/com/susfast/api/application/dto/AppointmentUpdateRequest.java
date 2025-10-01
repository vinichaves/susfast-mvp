package br.com.susfast.api.application.dto;

import br.com.susfast.api.domain.model.AppointmentStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AppointmentUpdateRequest {
    private String notes;
    private AppointmentStatus status;
}