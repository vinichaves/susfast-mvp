package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.ScheduleSlot;
import br.com.susfast.api.domain.model.ScheduleStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.time.LocalDateTime;
import java.util.Optional;

public interface ScheduleSlotRepository extends JpaRepository<ScheduleSlot, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<ScheduleSlot> findById(Long id);

    Page<ScheduleSlot> findByFacilityIdAndStatusAndStartTsBetween(
            Long facilityId,
            ScheduleStatus status,
            LocalDateTime from,
            LocalDateTime to,
            Pageable pageable);
}
