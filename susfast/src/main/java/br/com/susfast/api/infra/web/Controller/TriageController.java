package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.TriageTicketCreateRequest;
import br.com.susfast.api.application.dto.TriageTicketResponse;
import br.com.susfast.api.application.dto.TriageTicketUpdateRequest;
import br.com.susfast.api.domain.model.TriageStatus;
import br.com.susfast.api.domain.model.TriageTicket;
import br.com.susfast.api.domain.service.TriageTicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/triage/tickets")
@RequiredArgsConstructor
public class TriageController {

    private final TriageTicketService service;

    @PostMapping
    public ResponseEntity<TriageTicketResponse> create(@RequestBody @Valid TriageTicketCreateRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TriageTicketResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<TriageTicket>> list(
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) TriageStatus status,
            @ParameterObject Pageable pageable
    ) {
        return ResponseEntity.ok(service.list(patientId, status, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TriageTicketResponse> update(@PathVariable Long id,
                                                       @RequestBody @Valid TriageTicketUpdateRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
