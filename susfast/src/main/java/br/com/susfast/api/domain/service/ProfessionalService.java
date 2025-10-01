package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.ProfessionalRequest;
import br.com.susfast.api.application.dto.ProfessionalResponse;
import br.com.susfast.api.application.mappers.ProfessionalMapper;
import br.com.susfast.api.domain.model.Facility;
import br.com.susfast.api.domain.model.Professional;
import br.com.susfast.api.domain.repository.FacilityRepository;
import br.com.susfast.api.domain.repository.ProfessionalRepository;
import br.com.susfast.api.infra.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfessionalService {

    private final ProfessionalRepository professionalRepository;
    private final FacilityRepository facilityRepository;

    @Transactional
    public ProfessionalResponse create(ProfessionalRequest request) {
        Facility facility = fetchFacility(request.getFacilityId());
        Professional saved = professionalRepository.save(ProfessionalMapper.toEntity(request, facility));
        return ProfessionalMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<ProfessionalResponse> list(Pageable pageable) {
        return professionalRepository.findAll(pageable).map(ProfessionalMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ProfessionalResponse getById(Long id) {
        Professional p = professionalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professional not found: " + id));
        return ProfessionalMapper.toResponse(p);
    }

    @Transactional
    public ProfessionalResponse update(Long id, ProfessionalRequest request) {
        Professional entity = professionalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professional not found: " + id));
        Facility facility = fetchFacility(request.getFacilityId());
        ProfessionalMapper.copyToEntity(request, entity, facility);
        return ProfessionalMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        Professional entity = professionalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professional not found: " + id));
        professionalRepository.delete(entity);
    }

    private Facility fetchFacility(Long facilityId) {
        if (facilityId == null) return null;
        return facilityRepository.findById(facilityId)
                .orElseThrow(() -> new NotFoundException("Facility not found: " + facilityId));
    }
}