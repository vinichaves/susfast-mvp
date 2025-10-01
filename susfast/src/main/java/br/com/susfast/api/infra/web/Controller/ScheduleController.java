package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.AvailabilityItemResponse;
import br.com.susfast.api.domain.model.ScheduleStatus;
import br.com.susfast.api.domain.repository.ScheduleSlotRepository;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
    private final ScheduleSlotRepository slotRepository;

    public ScheduleController(ScheduleSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @GetMapping("/availability")
    public ResponseEntity<Page<AvailabilityItemResponse>> availability(
            @RequestParam Long facilityId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.asc("startTs")));
        var out = slotRepository.findByFacilityIdAndStatusAndStartTsBetween(facilityId, ScheduleStatus.AVAILABLE, from, to, pageable)
                .map(s -> new AvailabilityItemResponse(
                        s.getId(),
                        s.getProfessional() != null ? s.getProfessional().getId() : null,
                        s.getFacility() != null ? s.getFacility().getId() : null,
                        s.getStartTs(),
                        s.getEndTs()
                ));
        return ResponseEntity.ok(out);
    }
}
