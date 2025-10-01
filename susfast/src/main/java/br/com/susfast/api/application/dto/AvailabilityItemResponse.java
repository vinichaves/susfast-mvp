package br.com.susfast.api.application.dto;
import java.time.LocalDateTime;
public record AvailabilityItemResponse(Long slotId, Long professionalId, Long facilityId, LocalDateTime start, LocalDateTime end) {}
