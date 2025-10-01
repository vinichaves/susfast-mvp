package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.RecordCreateRequest;
import br.com.susfast.api.application.dto.RecordResponse;
import br.com.susfast.api.application.dto.RecordUpdateRequest;
import br.com.susfast.api.domain.service.MedicalRecordService;
import br.com.susfast.api.infra.security.CurrentUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;


@RestController
@RequestMapping("/records" )
@RequiredArgsConstructor
public class RecordsController {


    private final MedicalRecordService service;
    private final CurrentUser currentUser;


    @PostMapping
    public ResponseEntity<RecordResponse> create(@RequestBody @Valid RecordCreateRequest req) {
        var response = service.create(req, currentUser);
        return ResponseEntity.created(URI.create("/records/" + response.id())).body(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<RecordResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id, currentUser));
    }

    @GetMapping
    public ResponseEntity<Page<RecordResponse>> list(
            @RequestParam(required = false) Long patientId,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        if (patientId != null) {
            return ResponseEntity.ok(service.listByPatient(patientId, pageable, currentUser));
        } else {
            return ResponseEntity.ok(service.listAll(pageable, currentUser));
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<RecordResponse> update(@PathVariable Long id,
                                                 @RequestBody @Valid RecordUpdateRequest req) {
        return ResponseEntity.ok(service.update(id, req, currentUser));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}