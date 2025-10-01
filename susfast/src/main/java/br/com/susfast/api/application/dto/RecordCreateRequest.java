package br.com.susfast.api.application.dto;
import br.com.susfast.api.domain.model.RecordType;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

public record RecordCreateRequest(
        @NotNull Long patientId,
        Long appointmentId,
        @NotNull RecordType type,
        @NotNull Map<String, Object> content
) {}
