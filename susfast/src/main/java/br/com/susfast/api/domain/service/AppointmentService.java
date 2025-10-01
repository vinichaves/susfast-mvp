package br.com.susfast.api.domain.service;


import br.com.susfast.api.application.dto.AppointmentCreateRequest;
import br.com.susfast.api.application.dto.AppointmentResponse;
import br.com.susfast.api.application.dto.AppointmentUpdateRequest;
import br.com.susfast.api.domain.model.*;
import br.com.susfast.api.domain.repository.*;
import br.com.susfast.api.infra.exception.BadRequestException;
import br.com.susfast.api.infra.exception.ConflictException;
import br.com.susfast.api.infra.exception.ForbiddenException;
import br.com.susfast.api.infra.exception.NotFoundException;
import br.com.susfast.api.infra.security.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final CurrentUser currentUser;
    private final AppointmentRepository appointmentRepository;
    private final ScheduleSlotRepository slotRepository;
    private final PatientRepository patientRepository;
    private final ProfessionalRepository professionalRepository;
    private final FacilityRepository facilityRepository;
    private final TriageTicketRepository ticketRepository;

    // CREATE
    @Transactional
    public AppointmentResponse create(AppointmentCreateRequest req) {

        // 1) Regras de autorização por perfil
        if ("PATIENT".equals(currentUser.role())) {
            if (currentUser.patientId() == null || !currentUser.patientId().equals(req.patientId())) {
                throw new ForbiddenException("Patient not allowed for this token");
            }
        }

        // 2) Carregar slot (ideal: método com @Lock PESSIMISTIC_WRITE)
        var slot = slotRepository.findById(req.scheduleSlotId())
                .orElseThrow(() -> new NotFoundException("Schedule slot not found: " + req.scheduleSlotId()));

        // 3) Validar coerência do slot com professional/facility informados
        if (slot.getProfessional() == null || !slot.getProfessional().getId().equals(req.professionalId())) {
            throw new BadRequestException("Schedule slot does not belong to the informed professional");
        }
        if (slot.getFacility() == null || !slot.getFacility().getId().equals(req.facilityId())) {
            throw new BadRequestException("Schedule slot does not belong to the informed facility");
        }
        if (slot.getStatus() != ScheduleStatus.AVAILABLE) {
            throw new ConflictException("Schedule slot not available");
        }

        // 4) Carregar demais entidades
        var patient      = patientRepository.findById(req.patientId())
                .orElseThrow(() -> new NotFoundException("Patient not found: " + req.patientId()));
        var professional = professionalRepository.findById(req.professionalId())
                .orElseThrow(() -> new NotFoundException("Professional not found: " + req.professionalId()));
        var facility     = facilityRepository.findById(req.facilityId())
                .orElseThrow(() -> new NotFoundException("Facility not found: " + req.facilityId()));

        TriageTicket ticket = null;
        if (req.triageTicketId() != null) {
            ticket = ticketRepository.findById(req.triageTicketId())
                    .orElseThrow(() -> new NotFoundException("Triage ticket not found: " + req.triageTicketId()));

            // (opcional) sanidades de domínio
            if (ticket.getPatient() != null && !ticket.getPatient().getId().equals(patient.getId())) {
                throw new BadRequestException("Triage ticket does not belong to patient " + patient.getId());
            }
            if (ticket.getFacility() != null && !ticket.getFacility().getId().equals(facility.getId())) {
                throw new BadRequestException("Triage ticket does not belong to facility " + facility.getId());
            }
        }

        // 5) BOOK no slot
        slot.setStatus(ScheduleStatus.BOOKED);

        // 6) Criar Appointment (usa nomes da sua entity: scheduledAt / endTs)
        var appt = Appointment.builder()
                .patient(patient)
                .professional(professional)
                .facility(facility)
                .slot(slot)
                .triageTicket(ticket)
                // Atenção: use os getters reais da sua ScheduleSlot
                // Se for startTs/endTs, mantenha abaixo; se for startTime/endTime, troque os métodos.
                .scheduledAt(slot.getStartTs().atOffset(ZoneOffset.UTC))
                .endTs(slot.getEndTs().atOffset(ZoneOffset.UTC))
                .status(AppointmentStatus.SCHEDULED)
                .notes(req.reason())
                .build();

        appt = appointmentRepository.save(appt);
        return toResponse(appt);
    }

    // READ - listar todos
    @Transactional(readOnly = true)
    public List<AppointmentResponse> listAll() {
        return appointmentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    // READ - buscar por id
    @Transactional(readOnly = true)
    public AppointmentResponse getById(Long id) {
        var appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found: " + id));
        return toResponse(appt);
    }

    // UPDATE - alterar status/notas
    @Transactional
    public AppointmentResponse update(Long id, AppointmentUpdateRequest req) {
        var appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found: " + id));

        if (req.getNotes() != null)  appt.setNotes(req.getNotes());
        if (req.getStatus() != null) appt.setStatus(req.getStatus());

        return toResponse(appt);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        var appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found: " + id));
        appointmentRepository.delete(appt);
    }

    // ----- Mapper -----
    private AppointmentResponse toResponse(Appointment a) {
        return AppointmentResponse.builder()
                .id(a.getId())
                .patientId(a.getPatient().getId())
                .professionalId(a.getProfessional().getId())
                .facilityId(a.getFacility().getId())
                .slotId(a.getSlot() != null ? a.getSlot().getId() : null)
                .triageTicketId(a.getTriageTicket() != null ? a.getTriageTicket().getId() : null)
                .scheduledAt(a.getScheduledAt())
                .endTs(a.getEndTs())
                .status(a.getStatus())
                .notes(a.getNotes())
                .build();
    }
}