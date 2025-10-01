package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.ProfessionalSlot;
import br.com.susfast.api.domain.model.ProfessionalSlot.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface ProfessionalSlotRepository extends JpaRepository<ProfessionalSlot, Long> {

    @Query("""
                select s from ProfessionalSlot s
                where s.professional.id = :professionalId
                  and s.startTime < :end
                  and s.endTime   > :start
                  and s.status = :status
            """)
    List<ProfessionalSlot> findOverlaps(
            @Param("professionalId") Long professionalId,
            @Param("start") OffsetDateTime start,
            @Param("end") OffsetDateTime end,
            @Param("status") SlotStatus status
    );

    @Query("""
                select s from ProfessionalSlot s
                where s.professional.id = :professionalId
                  and s.startTime >= :start
                  and s.endTime   <= :end
                  and s.status = :status
                order by s.startTime asc
            """)
    List<ProfessionalSlot> findAvailability(
            @Param("professionalId") Long professionalId,
            @Param("start") OffsetDateTime start,
            @Param("end") OffsetDateTime end,
            @Param("status") SlotStatus status
    );
}