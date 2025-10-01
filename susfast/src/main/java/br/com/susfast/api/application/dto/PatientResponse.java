package br.com.susfast.api.application.dto;

import java.time.LocalDate;

public record PatientResponse(
        long id,
        String name,
        String cpf,
        String email,
        LocalDate birthDate,
        String phone
) {}

