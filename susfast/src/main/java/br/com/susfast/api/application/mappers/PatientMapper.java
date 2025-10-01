package br.com.susfast.api.application.mappers;


import br.com.susfast.api.application.dto.PatientResponse;
import br.com.susfast.api.domain.model.Patient;

public class PatientMapper {
    public static PatientResponse toResponse(Patient p) {
        return new PatientResponse(
                p.getId(), p.getName(), p.getCpf(), p.getEmail(), p.getBirthDate(), p.getPhone()
        );
    }
}