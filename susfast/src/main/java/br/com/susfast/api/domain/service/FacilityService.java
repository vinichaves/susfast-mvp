package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.FacilityRequest;
import br.com.susfast.api.application.dto.FacilityResponse;
import br.com.susfast.api.domain.model.Facility;
import br.com.susfast.api.domain.repository.FacilityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FacilityService {

    private final FacilityRepository facilityRepository;

    @Transactional
    public FacilityResponse create(FacilityRequest req) {
        Facility f = Facility.builder()
                .name(req.getName())
                .cnes(req.getCnes())
                .address(req.getAddress())
                .city(req.getCity())
                .uf(req.getUf())
                .latitude(req.getLatitude())
                .longitude(req.getLongitude())
                .build();
        return toResponse(facilityRepository.save(f));
    }

    @Transactional(readOnly = true)
    public Page<FacilityResponse> list(Pageable pageable) {
        return facilityRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public FacilityResponse get(Long id) {
        Facility f = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Facility not found: " + id));
        return toResponse(f);
    }

    @Transactional
    public FacilityResponse update(Long id, FacilityRequest req) {
        Facility f = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Facility not found: " + id));
        f.setName(req.getName());
        f.setCnes(req.getCnes());
        f.setAddress(req.getAddress());
        f.setCity(req.getCity());
        f.setUf(req.getUf());
        f.setLatitude(req.getLatitude());
        f.setLongitude(req.getLongitude());
        return toResponse(f);
    }

    @Transactional
    public void delete(Long id) {
        if (!facilityRepository.existsById(id))
            throw new IllegalArgumentException("Facility not found: " + id);
        facilityRepository.deleteById(id);
    }

    private FacilityResponse toResponse(Facility f) {
        return FacilityResponse.builder()
                .id(f.getId())
                .name(f.getName())
                .cnes(f.getCnes())
                .address(f.getAddress())
                .city(f.getCity())
                .uf(f.getUf())
                .latitude(f.getLatitude())
                .longitude(f.getLongitude())
                .build();
    }
}