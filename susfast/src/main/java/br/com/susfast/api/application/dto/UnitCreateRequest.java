package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.*;

public record UnitCreateRequest(
        @NotBlank String name,
        String cnpj,
        String city,
        @Size(max=2) String uf,
        boolean telemedicine
) {}