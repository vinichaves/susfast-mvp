package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.SlotBulkCreateRequest;
import br.com.susfast.api.application.dto.SlotResponse;
import br.com.susfast.api.domain.model.ProfessionalSlot.SlotStatus;
import br.com.susfast.api.domain.service.ProfessionalSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/professionals/{professionalId}/slots")
@RequiredArgsConstructor
public class ProfessionalSlotController {

    private final ProfessionalSlotService slotService;

    @PostMapping
    public ResponseEntity<List<SlotResponse>> bulkCreate(
            @PathVariable("professionalId") Long professionalId,
            @RequestBody @Valid SlotBulkCreateRequest request) {
        return ResponseEntity.ok(slotService.bulkCreate(professionalId, request));
    }

    @GetMapping("/availability")
    public ResponseEntity<List<SlotResponse>> availability(
            @PathVariable("professionalId") Long professionalId,
            @RequestParam(name = "start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam(name = "end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime end) {
        return ResponseEntity.ok(slotService.availability(professionalId, start, end));
    }

    @DeleteMapping("/{slotId}")
    public ResponseEntity<Void> delete(
            @PathVariable("professionalId") Long professionalId,
            @PathVariable("slotId") Long slotId) {
        slotService.delete(professionalId, slotId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{slotId}/status")
    public ResponseEntity<SlotResponse> changeStatus(
            @PathVariable("professionalId") Long professionalId,
            @PathVariable("slotId") Long slotId,
            @RequestParam(name = "status") SlotStatus status) {
        return ResponseEntity.ok(slotService.changeStatus(professionalId, slotId, status));
    }
}