package br.com.susfast.api.application.mappers;

import br.com.susfast.api.application.dto.RecordResponse;
import br.com.susfast.api.domain.model.MedicalRecordEntry;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RecordMapper {

    private final ObjectMapper objectMapper;

    @SuppressWarnings("unchecked")
    public Map<String, Object> convertContentToMap(Object content) throws JsonProcessingException {
        if (content == null) return null;
        if (content instanceof Map) return (Map<String, Object>) content;
        if (content instanceof String s) {
            return objectMapper.readValue(s, Map.class);
        }
        String jsonString = objectMapper.writeValueAsString(content);
        return objectMapper.readValue(jsonString, Map.class);
    }

    @SuppressWarnings("unchecked")
    public RecordResponse toResponse(MedicalRecordEntry entity) {
        Object parsedContent = entity.getContent();

        return new RecordResponse(
                entity.getId(),
                entity.getPatient() != null ? entity.getPatient().getId() : null,
                entity.getAppointment() != null ? entity.getAppointment().getId() : null,
                entity.getType(),
                parsedContent,
                entity.getCreatedAt()
        );
    }
}