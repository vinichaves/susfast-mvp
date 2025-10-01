package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.UnitSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface UnitScheduleRepository extends JpaRepository<UnitSchedule, Long> {
    List<UnitSchedule> findByUnit_IdAndAvailableDate(Long unitId, LocalDate availableDate);
}