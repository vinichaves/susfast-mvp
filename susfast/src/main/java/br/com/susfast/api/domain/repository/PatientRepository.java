package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByCpf(String cpf);
    List<Patient> findByNameContainingIgnoreCase(String name);
}