package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
}