package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.*;

public record ScheduleCreateRequest(
        @NotBlank String date, // yyyy-MM-dd
        @Min(1) int capacity
) {}