package br.com.susfast.api.application.dto;

import br.com.susfast.api.domain.model.RecordType;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Map;

public record MedicalRecordEntryRequest(
        Long patientId,
        Long appointmentId,
        RecordType type,
        Map<String,Object> content
) {}