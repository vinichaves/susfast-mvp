package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.Professional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessionalRepository extends JpaRepository<Professional, Long> {
}