package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.TriageTicketCancelRequest;
import br.com.susfast.api.application.dto.TriageTicketResponse;
import br.com.susfast.api.domain.service.TriageTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/triage/tickets")
@RequiredArgsConstructor
public class TriageTransitionsController {

    private final TriageTicketService service;

    @PatchMapping("/{id}/start")
    public ResponseEntity<TriageTicketResponse> start(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.start(id));
    }

    @PatchMapping("/{id}/finish")
    public ResponseEntity<TriageTicketResponse> finish(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.finish(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<TriageTicketResponse> cancel(@PathVariable("id") Long id,
                                                       @RequestBody(required = false) TriageTicketCancelRequest body) {
        return ResponseEntity.ok(service.cancel(id, body));
    }
}