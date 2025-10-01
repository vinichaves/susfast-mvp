package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.QueueItemResponse;
import br.com.susfast.api.domain.model.TriageStatus;
import br.com.susfast.api.domain.repository.TriageTicketRepository;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/queue")
public class QueueController {
    private final TriageTicketRepository ticketRepository;

    public QueueController(TriageTicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @GetMapping
    public ResponseEntity<Page<QueueItemResponse>> list(
            @RequestParam Long facilityId,
            @RequestParam(defaultValue = "WAITING") TriageStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Sort sort = Sort.by(Sort.Order.desc("priority"), Sort.Order.asc("createdAt"));
        Pageable pageable = PageRequest.of(page, size, sort);
        var pageData = ticketRepository.findByFacilityIdAndStatus(facilityId, status, pageable)
                .map(t -> new QueueItemResponse(
                        t.getId(),
                        t.getPatient() != null ? t.getPatient().getId() : null,
                        t.getPriority(),
                        t.getStatus(),
                        t.getCreatedAt(),
                        t.getScore()
                ));
        return ResponseEntity.ok(pageData);
    }
}
