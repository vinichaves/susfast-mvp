package br.com.susfast.api.application.mappers;

import br.com.susfast.api.application.dto.ProfessionalRequest;
import br.com.susfast.api.application.dto.ProfessionalResponse;
import br.com.susfast.api.domain.model.Facility;
import br.com.susfast.api.domain.model.Professional;

public class ProfessionalMapper {

    public static Professional toEntity(ProfessionalRequest req, Facility facility) {
        return Professional.builder()
                .name(req.getName())
                .specialty(req.getSpecialty())
                .crmCns(req.getCrmCns())
                .facility(facility)
                .build();
    }

    public static void copyToEntity(ProfessionalRequest req, Professional entity, Facility facility) {
        entity.setName(req.getName());
        entity.setSpecialty(req.getSpecialty());
        entity.setCrmCns(req.getCrmCns());
        entity.setFacility(facility);
    }

    public static ProfessionalResponse toResponse(Professional p) {
        return ProfessionalResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .specialty(p.getSpecialty())
                .crmCns(p.getCrmCns())
                .facilityId(p.getFacility() != null ? p.getFacility().getId() : null)
                .build();
    }
}