package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.RecordCreateRequest;
import br.com.susfast.api.application.dto.RecordResponse;
import br.com.susfast.api.application.dto.RecordUpdateRequest;
import br.com.susfast.api.infra.security.CurrentUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface MedicalRecordService {
    RecordResponse create(RecordCreateRequest req, CurrentUser currentUser);

    RecordResponse getById(Long id, CurrentUser currentUser);

    Page<RecordResponse> listByPatient(Long patientId, Pageable pageable, CurrentUser currentUser);

    RecordResponse update(Long id, RecordUpdateRequest req, CurrentUser currentUser);

    void delete(Long id, CurrentUser currentUser);

    Page<RecordResponse> listAll(Pageable pageable, CurrentUser currentUser);

}
