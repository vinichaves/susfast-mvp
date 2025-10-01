package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.*;
import br.com.susfast.api.domain.model.*;
import br.com.susfast.api.domain.repository.*;
import br.com.susfast.api.infra.exception.BadRequestException;
import br.com.susfast.api.infra.exception.ForbiddenException;
import br.com.susfast.api.infra.exception.NotFoundException;
import br.com.susfast.api.infra.ratelimit.RateLimiterService;
import br.com.susfast.api.infra.security.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TriageTicketService {

    private final CurrentUser currentUser;
    private final RateLimiterService rateLimiter;
    private final TriageService triageService;
    private final TriageTicketRepository ticketRepository;
    private final PatientRepository patientRepository;
    private final FacilityRepository facilityRepository;

    @Transactional
    public TriageTicketResponse create(TriageTicketCreateRequest req) {
        if ("PATIENT".equals(currentUser.role())) {
            if (currentUser.patientId() == null || !currentUser.patientId().equals(req.patientId())) {
                throw new ForbiddenException("Patient not allowed for this token");
            }
        }

        var patient = patientRepository.findById(req.patientId())
                .orElseThrow(() -> new NotFoundException("Patient not found: " + req.patientId()));

        Facility facility = null;
        if (req.preferredFacilityId() != null) {
            facility = facilityRepository.findById(req.preferredFacilityId())
                    .orElseThrow(() -> new NotFoundException("Facility not found: " + req.preferredFacilityId()));
        }

        String rlKey = "triage:" + req.patientId();
        if (!rateLimiter.allow(rlKey, 5, 600)) {
            throw new BadRequestException("Rate limit exceeded for triage");
        }

        var result = triageService.evaluate(req.symptoms());

        var now = LocalDateTime.now();
        var ticket = TriageTicket.builder()
                .patient(patient)
                .facility(facility)
                .symptoms(req.symptoms())
                .priority(result.priority())
                .score(result.score())
                .status(TriageStatus.WAITING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();


        ticket = ticketRepository.save(ticket);

        return toResponse(ticket);
    }

    @Transactional(readOnly = true)
    public TriageTicket getByIdEntity(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Triage ticket not found: " + id));
    }

    @Transactional(readOnly = true)
    public TriageTicketResponse getById(Long id) {
        var t = getByIdEntity(id);
        return toResponse(t);
    }

    @Transactional(readOnly = true)
    public Page<TriageTicket> list(Long patientId, TriageStatus status, Pageable pageable) {
        if (patientId == null && status == null) {
            return ticketRepository.findAll(pageable);
        }
        if (patientId != null && status != null) {
            return ticketRepository.findByPatientIdAndStatus(patientId, status, pageable);
        }
        if (patientId != null) {
            return ticketRepository.findByPatientId(patientId, pageable);
        }
        return ticketRepository.findByStatus(status, pageable);
    }

    @Transactional
    public TriageTicketResponse update(Long id, TriageTicketUpdateRequest req) {
        var t = getByIdEntity(id);

        if (req.status() != null) {
            t.setStatus(req.status());
        }
        if (req.facilityId() != null) {
            var f = facilityRepository.findById(req.facilityId())
                    .orElseThrow(() -> new NotFoundException("Facility not found: " + req.facilityId()));
            t.setFacility(f);
        }
        t.setUpdatedAt(LocalDateTime.now());

        return toResponse(t);
    }

    @Transactional
    public void delete(Long id) {
        var t = getByIdEntity(id);
        ticketRepository.delete(t);
    }

    private static TriageTicketResponse toResponse(TriageTicket t) {
        return new TriageTicketResponse(
                t.getId(),
                t.getPatient() != null ? t.getPatient().getId() : null,
                t.getFacility() != null ? t.getFacility().getId() : null,
                t.getFacility() != null ? t.getFacility().getName() : null,
                t.getPriority(),
                t.getScore(),
                t.getStatus(),
                t.getCreatedAt(),
                t.getUpdatedAt()
        );
    }

    @Transactional
    public TriageTicketResponse start(Long id) {
        var t = getByIdEntity(id);
        if (t.getStatus() != TriageStatus.WAITING) {
            throw new BadRequestException("Only WAITING tickets can be started");
        }
        t.setStatus(TriageStatus.IN_ATTENDANCE);
        t.setUpdatedAt(LocalDateTime.now());
        return toResponse(t);
    }

    @Transactional
    public TriageTicketResponse finish(Long id) {
        var t = getByIdEntity(id);
        if (t.getStatus() != TriageStatus.IN_ATTENDANCE) {
            throw new BadRequestException("Only IN_ATTENDANCE tickets can be finished");
        }
        t.setStatus(TriageStatus.FINISHED);
        t.setUpdatedAt(LocalDateTime.now());
        return toResponse(t);
    }

    @Transactional
    public TriageTicketResponse cancel(Long id, TriageTicketCancelRequest body) {
        var t = getByIdEntity(id);
        if (t.getStatus() == TriageStatus.FINISHED) {
            throw new BadRequestException("FINISHED tickets cannot be cancelled");
        }
        t.setStatus(TriageStatus.CANCELLED);
        t.setUpdatedAt(LocalDateTime.now());
        return toResponse(t);
    }
}
