package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.PatientCreateRequest;
import br.com.susfast.api.application.dto.PatientResponse;
import br.com.susfast.api.application.dto.PatientUpdateRequest;
import br.com.susfast.api.domain.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/patients") @RequiredArgsConstructor
public class PatientsController {
    private final PatientService service;

    @PostMapping
    public ResponseEntity<PatientResponse> create(@Valid @RequestBody PatientCreateRequest req){
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> get(@PathVariable String id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    public ResponseEntity<List<PatientResponse>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientResponse> update(@PathVariable String id, @RequestBody PatientUpdateRequest req){
        return ResponseEntity.ok(service.update(id, req));
    }
}