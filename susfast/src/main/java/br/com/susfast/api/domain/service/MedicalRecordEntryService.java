package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.MedicalRecordEntryRequest;
import br.com.susfast.api.domain.model.MedicalRecordEntry;
import br.com.susfast.api.domain.repository.AppointmentRepository;
import br.com.susfast.api.domain.repository.MedicalRecordEntryRepository;
import br.com.susfast.api.domain.repository.PatientRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MedicalRecordEntryService {

    private final ObjectMapper objectMapper;
    private final PatientRepository patientRepo;
    private final AppointmentRepository appointmentRepo;
    private final MedicalRecordEntryRepository repo;

    public MedicalRecordEntry create(MedicalRecordEntryRequest req) {
        var patient = patientRepo.getReferenceById(req.patientId());
        var appointment = appointmentRepo.getReferenceById(req.appointmentId());

        var entity = MedicalRecordEntry.builder()
                .patient(patient)
                .appointment(appointment)
                .type(req.type())
                .content(req.content())
                .createdAt(LocalDateTime.now())
                .build();

        return repo.save(entity);
    }
}