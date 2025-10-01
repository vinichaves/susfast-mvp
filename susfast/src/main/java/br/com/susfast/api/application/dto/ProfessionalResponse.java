package br.com.susfast.api.application.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfessionalResponse {
    private Long id;
    private String name;
    private String specialty;
    private String crmCns;
    private Long facilityId;
}