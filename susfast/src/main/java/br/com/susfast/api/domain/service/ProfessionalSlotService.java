package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.*;
import br.com.susfast.api.domain.model.*;
import br.com.susfast.api.domain.model.ProfessionalSlot.SlotStatus;
import br.com.susfast.api.domain.repository.FacilityRepository;
import br.com.susfast.api.domain.repository.ProfessionalRepository;
import br.com.susfast.api.domain.repository.ProfessionalSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessionalSlotService {

    private final ProfessionalRepository professionalRepository;
    private final FacilityRepository facilityRepository;
    private final ProfessionalSlotRepository slotRepository;

    @Transactional
    public List<SlotResponse> bulkCreate(Long professionalId, SlotBulkCreateRequest req) {
        Professional professional = professionalRepository.findById(professionalId)
                .orElseThrow(() -> new IllegalArgumentException("Professional not found: " + professionalId));

        Facility facility = facilityRepository.findById(req.getFacilityId())
                .orElseThrow(() -> new IllegalArgumentException("Facility not found: " + req.getFacilityId()));

        // (Opcional) garantir que o professional pertence à mesma facility
        if (professional.getFacility() == null || !professional.getFacility().getId().equals(facility.getId())) {
            throw new IllegalArgumentException("Professional does not belong to facility: " + facility.getId());
        }

        List<SlotResponse> responses = new ArrayList<>();

        for (SlotItemRequest item : req.getSlots()) {
            OffsetDateTime start = item.getStart();
            OffsetDateTime end = item.getEnd();

            if (!end.isAfter(start)) {
                throw new IllegalArgumentException("Slot end must be after start: " + start + " -> " + end);
            }

            // impedir sobreposição com outros AVAILABLE (BOOKED/BLOCKED não liberam)
            boolean hasOverlap = !slotRepository
                    .findOverlaps(professionalId, start, end, SlotStatus.AVAILABLE).isEmpty();
            if (hasOverlap) {
                throw new IllegalArgumentException("Overlapping slot for professional " + professionalId
                        + " in " + start + " - " + end);
            }

            ProfessionalSlot slot = ProfessionalSlot.builder()
                    .professional(professional)
                    .facility(facility)
                    .startTime(start)
                    .endTime(end)
                    .status(SlotStatus.AVAILABLE)
                    .build();

            try {
                slot = slotRepository.save(slot);
            } catch (DataIntegrityViolationException e) {
                continue;
            }

            responses.add(toResponse(slot));
        }
        return responses;
    }

    @Transactional(readOnly = true)
    public List<SlotResponse> availability(Long professionalId, OffsetDateTime start, OffsetDateTime end) {
        List<ProfessionalSlot> list = slotRepository
                .findAvailability(professionalId, start, end, SlotStatus.AVAILABLE);
        return list.stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long professionalId, Long slotId) {
        ProfessionalSlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new IllegalArgumentException("Slot not found: " + slotId));
        if (!slot.getProfessional().getId().equals(professionalId)) {
            throw new IllegalArgumentException("Slot does not belong to professional: " + professionalId);
        }
        if (slot.getStatus() == SlotStatus.BOOKED) {
            throw new IllegalStateException("Cannot delete BOOKED slot; cancel appointment first.");
        }
        slotRepository.delete(slot);
    }

    @Transactional
    public SlotResponse changeStatus(Long professionalId, Long slotId, SlotStatus newStatus) {
        ProfessionalSlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new IllegalArgumentException("Slot not found: " + slotId));
        if (!slot.getProfessional().getId().equals(professionalId)) {
            throw new IllegalArgumentException("Slot does not belong to professional: " + professionalId);
        }
        slot.setStatus(newStatus);
        return toResponse(slot);
    }

    private SlotResponse toResponse(ProfessionalSlot s) {
        return SlotResponse.builder()
                .id(s.getId())
                .professionalId(s.getProfessional().getId())
                .facilityId(s.getFacility().getId())
                .start(s.getStartTime())
                .end(s.getEndTime())
                .status(s.getStatus().name())
                .build();
    }
}