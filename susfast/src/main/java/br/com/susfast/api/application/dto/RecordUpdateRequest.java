package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record RecordUpdateRequest(
        @NotBlank String type,
        @NotNull Object content
) {
}