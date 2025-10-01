package br.com.susfast.api.application.dto;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotResponse {

    private Long id;
    private Long professionalId;
    private Long facilityId;
    private OffsetDateTime start;
    private OffsetDateTime end;
    private String status; // AVAILABLE/BOOKED/BLOCKED
}