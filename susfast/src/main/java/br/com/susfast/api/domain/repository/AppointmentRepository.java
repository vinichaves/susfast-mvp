package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}