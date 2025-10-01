package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.PatientCreateRequest;
import br.com.susfast.api.application.dto.PatientResponse;
import br.com.susfast.api.application.dto.PatientUpdateRequest;
import br.com.susfast.api.application.mappers.PatientMapper;
import br.com.susfast.api.domain.model.Patient;
import br.com.susfast.api.domain.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;

    @Transactional
    public PatientResponse create(PatientCreateRequest req) {
        if (repository.existsByCpf(req.cpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }
        var patient = Patient.builder()
                .name(req.name())
                .cpf(req.cpf())
                .email(req.email())
                .birthDate(req.birthDate())
                .phone(req.phone())
                .build();

        return PatientMapper.toResponse(repository.save(patient));
    }

    public PatientResponse get(String id) {
        var p = repository.findById(Long.parseLong(id))
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado"));
        return PatientMapper.toResponse(p);
    }

    public List<PatientResponse> listAll() {
        return repository.findAll()
                .stream()
                .map(p -> new PatientResponse(
                        p.getId(),
                        p.getName(),
                        p.getCpf(),
                        p.getEmail(),
                        p.getBirthDate(),
                        p.getPhone()
                ))
                .toList();
    }

    @Transactional
    public PatientResponse update(String id, PatientUpdateRequest req) {
        var p = repository.findById(Long.parseLong(id))
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado"));
        if (req.name() != null)  p.setName(req.name());
        if (req.email() != null) p.setEmail(req.email());
        if (req.phone() != null) p.setPhone(req.phone());
        return PatientMapper.toResponse(repository.save(p));
    }
}