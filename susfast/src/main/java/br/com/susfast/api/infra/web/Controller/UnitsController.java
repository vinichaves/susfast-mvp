package br.com.susfast.api.infra.web.Controller;


import br.com.susfast.api.application.dto.ScheduleCreateRequest;
import br.com.susfast.api.application.dto.ScheduleResponse;
import br.com.susfast.api.application.dto.UnitCreateRequest;
import br.com.susfast.api.application.dto.UnitResponse;
import br.com.susfast.api.domain.service.UnitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/units")
@RequiredArgsConstructor
public class UnitsController {
    private final UnitService service;

    @PostMapping
    public ResponseEntity<UnitResponse> create(@Valid @RequestBody UnitCreateRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UnitResponse> get(@PathVariable String id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    public ResponseEntity<List<UnitResponse>> list(
            @RequestParam(value = "city", required = false) String city,
            @RequestParam(value = "uf", required = false) String uf) {

        return ResponseEntity.ok(service.list(city, uf));
    }

    @PostMapping("/{id}/schedules")
    public ResponseEntity<ScheduleResponse> addSchedule(@PathVariable String id,
                                                        @Valid @RequestBody ScheduleCreateRequest req) {
        return ResponseEntity.ok(service.addSchedule(id, req));
    }

    @GetMapping("/{id}/schedules")
    public ResponseEntity<List<ScheduleResponse>> availability(@PathVariable String id,
                                                               @RequestParam String date) {
        return ResponseEntity.ok(service.availability(id, date));
    }
}