package br.com.susfast.api.domain.service.impl;

import br.com.susfast.api.application.dto.RecordCreateRequest;
import br.com.susfast.api.application.dto.RecordResponse;
import br.com.susfast.api.application.dto.RecordUpdateRequest;
import br.com.susfast.api.application.mappers.RecordMapper;
import br.com.susfast.api.domain.model.MedicalRecordEntry;
import br.com.susfast.api.domain.model.RecordType;
import br.com.susfast.api.domain.repository.AppointmentRepository;
import br.com.susfast.api.domain.repository.MedicalRecordEntryRepository;
import br.com.susfast.api.domain.repository.PatientRepository;
import br.com.susfast.api.domain.service.MedicalRecordService;
import br.com.susfast.api.infra.security.CurrentUser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {


    private final MedicalRecordEntryRepository recordRepo;
    private final PatientRepository patientRepo;
    private final AppointmentRepository appointmentRepo;
    private final RecordMapper mapper;


    private static boolean isProfessionalOrAdmin(CurrentUser user) {
        return "PROFESSIONAL".equals(user.role()) || "ADMIN".equals(user.role());
    }


    @Override
    @Transactional
    public RecordResponse create(RecordCreateRequest req, CurrentUser currentUser) {
        if (!isProfessionalOrAdmin(currentUser)) {
            throw new AccessDeniedException("Apenas profissionais de saúde ou administradores podem criar registros.");
        }


        var patient = patientRepo.findById(req.patientId())
                .orElseThrow(() -> new NoSuchElementException("Paciente com ID %d não encontrado.".formatted(req.patientId())));


        var appointment = req.appointmentId() != null
                ? appointmentRepo.findById(req.appointmentId())
                .orElseThrow(() -> new NoSuchElementException("Agendamento com ID %d não encontrado.".formatted(req.appointmentId())))
                : null;


        if (appointment != null && appointment.getPatient() != null &&
                !appointment.getPatient().getId().equals(patient.getId())) {
            throw new IllegalArgumentException("O appointment informado não pertence ao paciente informado.");
        }


        MedicalRecordEntry entity;

        try {
            entity = MedicalRecordEntry.builder()
                    .patient(patient)
                    .appointment(appointment)
                    .type(req.type())
                    .content(req.content())
                    .createdAt(LocalDateTime.now())
                    .build();
        } catch (RuntimeJsonMappingException e) {
            throw new IllegalArgumentException("Conteúdo inválido para registro médico: " + e.getMessage(), e);
        }


        entity = recordRepo.save(entity);
        return mapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RecordResponse getById(Long id, CurrentUser currentUser) {
        var record = recordRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Registro médico %d não encontrado.".formatted(id)));


// Paciente só pode ver os próprios registros
        if ("PATIENT".equals(currentUser.role())) {
            if (currentUser.patientId() == null || !currentUser.patientId().equals(record.getPatient().getId())) {
                throw new AccessDeniedException("Acesso negado: paciente não autorizado.");
            }
        }
        return mapper.toResponse(record);
    }


    @Override
    @Transactional(readOnly = true)
    public Page<RecordResponse> listByPatient(Long patientId, Pageable pageable, CurrentUser currentUser) {
        if ("PATIENT".equals(currentUser.role())) {
            if (currentUser.patientId() == null || !currentUser.patientId().equals(patientId)) {
                throw new AccessDeniedException("Acesso negado: paciente não autorizado.");
            }
        }


        patientRepo.findById(patientId)
                .orElseThrow(() -> new NoSuchElementException("Paciente %d não encontrado.".formatted(patientId)));


        return recordRepo.findByPatientId(patientId, pageable).map(mapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RecordResponse> listAll(Pageable pageable, CurrentUser currentUser) {
        if ("PATIENT".equals(currentUser.role())) {
            if (currentUser.patientId() == null) {
                throw new AccessDeniedException("Acesso negado: paciente sem vínculo no token.");
            }
            return recordRepo.findByPatientId(currentUser.patientId(), pageable)
                    .map(mapper::toResponse);
        }
        return recordRepo.findAll(pageable).map(mapper::toResponse);
    }

    @Override
    @Transactional
    public RecordResponse update(Long id, RecordUpdateRequest req, CurrentUser currentUser) {
        if (!isProfessionalOrAdmin(currentUser)) {
            throw new AccessDeniedException("Apenas profissionais de saúde ou administradores podem atualizar registros.");
        }


        var record = recordRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Registro médico %d não encontrado.".formatted(id)));


        record.setType(RecordType.valueOf(req.type()));
        try {
            record.setContent(mapper.convertContentToMap(req.content()));
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Conteúdo inválido para registro médico: " + e.getOriginalMessage(), e);
        }

        record = recordRepo.save(record);
        return mapper.toResponse(record);
    }


    @Override
    @Transactional
    public void delete(Long id, CurrentUser currentUser) {
        if (!isProfessionalOrAdmin(currentUser)) {
            throw new AccessDeniedException("Apenas profissionais de saúde ou administradores podem excluir registros.");
        }
        var record = recordRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Registro médico %d não encontrado.".formatted(id)));
        recordRepo.delete(record);
    }
}