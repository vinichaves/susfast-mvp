package br.com.susfast.api.infra.web.Controller;

import br.com.susfast.api.application.dto.ProfessionalRequest;
import br.com.susfast.api.application.dto.ProfessionalResponse;
import br.com.susfast.api.domain.service.ProfessionalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/professionals")
@RequiredArgsConstructor
public class ProfessionalController {

    private final ProfessionalService professionalService;

    @PostMapping
    public ResponseEntity<ProfessionalResponse> create(@RequestBody @Valid ProfessionalRequest request) {
        return ResponseEntity.ok(professionalService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<ProfessionalResponse>> list(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(professionalService.list(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessionalResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(professionalService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessionalResponse> update(@PathVariable Long id,
                                                       @RequestBody @Valid ProfessionalRequest request) {
        return ResponseEntity.ok(professionalService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        professionalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}