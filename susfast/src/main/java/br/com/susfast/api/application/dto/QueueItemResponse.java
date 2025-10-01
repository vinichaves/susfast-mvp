package br.com.susfast.api.application.dto;
import br.com.susfast.api.domain.model.Priority;
import br.com.susfast.api.domain.model.TriageStatus;
import java.time.LocalDateTime;
public record QueueItemResponse(Long ticketId, Long patientId, Priority priority, TriageStatus status, LocalDateTime createdAt, Integer score) {}
