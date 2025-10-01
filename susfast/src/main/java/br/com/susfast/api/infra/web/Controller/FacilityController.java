package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.FacilityRequest;
import br.com.susfast.api.application.dto.FacilityResponse;
import br.com.susfast.api.domain.service.FacilityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;

    @PostMapping
    public ResponseEntity<FacilityResponse> create(@RequestBody @Valid FacilityRequest request) {
        return ResponseEntity.ok(facilityService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<FacilityResponse>> list(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(facilityService.list(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacilityResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(facilityService.get(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacilityResponse> update(@PathVariable Long id,
                                                   @RequestBody @Valid FacilityRequest request) {
        return ResponseEntity.ok(facilityService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        facilityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
