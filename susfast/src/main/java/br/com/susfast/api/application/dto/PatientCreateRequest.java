package br.com.susfast.api.application.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PatientCreateRequest(
        @NotBlank String name,
        @NotBlank @Pattern(regexp="\\d{11}") String cpf,
        @Email String email,
        LocalDate birthDate,
        @Size(max=20) String phone
) {}