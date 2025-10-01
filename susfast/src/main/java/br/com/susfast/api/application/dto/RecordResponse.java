package br.com.susfast.api.application.dto;
import br.com.susfast.api.domain.model.RecordType;
import java.time.LocalDateTime;

public record RecordResponse(
        Long id,
        Long patientId,
        Long appointmentId,
        RecordType type,
        Object content,
        LocalDateTime createdAt
) {}
