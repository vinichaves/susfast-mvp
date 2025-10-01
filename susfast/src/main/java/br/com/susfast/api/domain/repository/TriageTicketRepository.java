package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TriageTicketRepository extends JpaRepository<TriageTicket, Long> {

    Page<TriageTicket> findByFacilityIdAndStatus(Long facilityId, TriageStatus status, Pageable pageable);

    Page<TriageTicket> findByPatientIdAndStatus(Long patientId, TriageStatus status, Pageable pageable);

    Page<TriageTicket> findByPatientId(Long patientId, Pageable pageable);

    Page<TriageTicket> findByStatus(TriageStatus status, Pageable pageable);
}
