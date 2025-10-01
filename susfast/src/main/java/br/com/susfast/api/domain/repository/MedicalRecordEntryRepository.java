package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.MedicalRecordEntry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRecordEntryRepository extends JpaRepository<MedicalRecordEntry, Long> {
    Page<MedicalRecordEntry> findByPatientId(Long patientId, Pageable pageable);
}
